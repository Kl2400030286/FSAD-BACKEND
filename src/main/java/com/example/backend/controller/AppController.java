package com.example.backend.controller;

import com.example.backend.dto.*;
import com.example.backend.entity.*;
import com.example.backend.repository.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.media.*;
import com.example.backend.payload.response.MessageResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:5173", maxAge = 3600)
@RestController
@RequestMapping("/api")
@Tag(name = "Application Controller", description = "Management of subjects, groups, submissions, and reviews")

// ✅ IMPORTANT: Enables JWT in Swagger
@SecurityRequirement(name = "bearerAuth")

public class AppController {

    @Autowired
    SubjectRepository subjectRepository;

    @Autowired
    ProjectGroupRepository projectGroupRepository;

    @Autowired
    SubmissionRepository submissionRepository;

    @Autowired
    ReviewRepository reviewRepository;

    @Autowired
    AssignmentRepository assignmentRepository;

    @Autowired
    GroupMemberRepository groupMemberRepository;

    @Autowired
    UserRepository userRepository;

    // --- ASSIGNMENTS ---
    @PostMapping("/assignments")
    @Operation(summary = "Create an assignment", description = "Teacher publishes a new assignment")
    public ResponseEntity<?> createAssignment(@RequestBody AssignmentDTO dto) {
        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        
        Assignment assignment = new Assignment();
        assignment.setSubject(subject);
        assignment.setTitle(dto.getTitle());
        assignment.setDescription(dto.getDescription());
        assignment.setDueDate(dto.getDueDate());
        assignment.setQuestionsFile(dto.getQuestionsFile());
        assignment.setQuestionsFileUrl(dto.getQuestionsFileUrl());
        
        assignmentRepository.save(assignment);
        return ResponseEntity.ok(new MessageResponse("Assignment created successfully!"));
    }

    @GetMapping("/assignments/subject/{subjectId}")
    public List<AssignmentDTO> getAssignmentsBySubject(@PathVariable Long subjectId) {
        return assignmentRepository.findBySubjectId(subjectId).stream()
                .map(a -> {
                    AssignmentDTO dto = new AssignmentDTO();
                    dto.setId(a.getId());
                    dto.setSubjectId(a.getSubject().getId());
                    dto.setTitle(a.getTitle());
                    dto.setDescription(a.getDescription());
                    dto.setDueDate(a.getDueDate());
                    dto.setQuestionsFile(a.getQuestionsFile());
                    dto.setQuestionsFileUrl(a.getQuestionsFileUrl());
                    return dto;
                }).collect(Collectors.toList());
    }

    @GetMapping("/subjects/{id}")
    @Operation(summary = "Get subject by ID", description = "Fetches a specific subject by its ID")
    public ResponseEntity<SubjectDTO> getSubjectById(@PathVariable Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        return ResponseEntity.ok(new SubjectDTO(
                subject.getId(),
                subject.getName(),
                subject.getCode(),
                subject.getDescription()));
    }

    // --- SUBJECTS ---
    @GetMapping("/subjects")
    @Operation(summary = "Get all subjects", description = "Fetches all subjects")
    public List<SubjectDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(subject -> new SubjectDTO(
                        subject.getId(),
                        subject.getName(),
                        subject.getCode(),
                        subject.getDescription()))
                .collect(Collectors.toList());
    }

    @PostMapping("/subjects")
    @PreAuthorize("hasRole('TEACHER')")
    @Operation(summary = "Create subject")
    public ResponseEntity<SubjectDTO> createSubject(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Subject object",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                    {
                                      "name": "Mathematics",
                                      "code": "MATH101",
                                      "description": "Foundations of calculus"
                                    }
                                    """
                            )
                    )
            )
            @RequestBody SubjectDTO subjectDTO) {

        Subject subject = new Subject();
        subject.setName(subjectDTO.getName());
        subject.setCode(subjectDTO.getCode());
        subject.setDescription(subjectDTO.getDescription());

        Subject saved = subjectRepository.save(subject);

        return ResponseEntity.ok(new SubjectDTO(
                saved.getId(),
                saved.getName(),
                saved.getCode(),
                saved.getDescription()));
    }

    // --- GROUPS ---
    @GetMapping("/groups/{subjectId}")
    @Operation(summary = "Get groups by subject")
    public List<ProjectGroupDTO> getGroupsBySubject(@PathVariable Long subjectId) {
        return projectGroupRepository.findBySubjectId(subjectId).stream()
                .map(g -> new ProjectGroupDTO(
                        g.getId(),
                        g.getName(),
                        g.getDescription(),
                        g.getSubject().getId(),
                        g.getMaxMembers()))
                .collect(Collectors.toList());
    }

    @PostMapping("/groups")
    @Operation(summary = "Create a new group")
    public ResponseEntity<ProjectGroupDTO> createGroup(@RequestBody ProjectGroupDTO dto) {

        // ✅ Validate subject
        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + dto.getSubjectId()));

        // ✅ Create group
        ProjectGroup group = new ProjectGroup();
        group.setName(dto.getName());
        group.setDescription(dto.getDescription());
        group.setSubject(subject);
        if (dto.getMaxMembers() != null) {
            group.setMaxMembers(dto.getMaxMembers());
        }

        // ✅ Save
        ProjectGroup saved = projectGroupRepository.save(group);

        // ✅ Return DTO
        return ResponseEntity.ok(new ProjectGroupDTO(
                saved.getId(),
                saved.getName(),
                saved.getDescription(),
                saved.getSubject().getId(),
                saved.getMaxMembers()
        ));
    }


    @GetMapping("/groups/{groupId}/members")
    @Operation(summary = "Get members of a group")
    public List<GroupMember> getGroupMembers(@PathVariable Long groupId) {
        return groupMemberRepository.findByGroupId(groupId);
    }

    @PostMapping("/groups/{groupId}/join")
    @Operation(summary = "Join a group")
    public ResponseEntity<?> joinGroup(@PathVariable Long groupId, @RequestParam String email) {
        ProjectGroup group = projectGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if already in a group for this subject
        List<GroupMember> existing = groupMemberRepository.findByGroupId(groupId); // Simplified check
        
        GroupMember member = new GroupMember();
        member.setGroup(group);
        member.setUser(user);
        groupMemberRepository.save(member);

        return ResponseEntity.ok(new MessageResponse("Joined group successfully"));
    }


    // --- SUBMISSIONS ---
    @GetMapping("/submissions/subject/{subjectId}")
    @Operation(summary = "Get submissions by subject")
    public List<SubmissionDTO> getSubmissionsBySubject(@PathVariable Long subjectId) {
        return submissionRepository.findBySubjectId(subjectId).stream()
                .map(s -> {
                    SubmissionDTO dto = new SubmissionDTO();
                    dto.setId(s.getId());
                    dto.setSubjectId(s.getSubject().getId());
                    dto.setGroupId(s.getGroup() != null ? s.getGroup().getId() : null);
                    dto.setTitle(s.getTitle());
                    dto.setDescription(s.getDescription());
                    dto.setSubmissionUrl(s.getSubmissionUrl());
                    dto.setSubmittedAt(s.getSubmittedAt());
                    dto.setFeedback(s.getFeedback());
                    dto.setScore(s.getScore());
                    dto.setUserId(s.getUser().getId());
                    dto.setUserName(s.getUser().getName());
                    dto.setAssignmentId(s.getAssignment() != null ? s.getAssignment().getId() : null);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @PostMapping("/submissions")
    @PreAuthorize("hasAnyRole('STUDENT','TEACHER')")
    @Operation(summary = "Create submission")
    public ResponseEntity<SubmissionDTO> createSubmission(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Submission object",
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                                    {
                                      "subjectId": 1,
                                      "groupId": 1,
                                      "title": "AI Chatbot",
                                      "description": "NLP Project",
                                      "submissionUrl": "https://github.com/project",
                                      "submittedAt": "2026-04-08T10:00:00"
                                    }
                                    """
                            )
                    )
            )
            @RequestBody SubmissionDTO dto) {

        Submission s = new Submission();
        s.setTitle(dto.getTitle());
        s.setDescription(dto.getDescription());
        s.setSubmissionUrl(dto.getSubmissionUrl());
        s.setSubmittedAt(dto.getSubmittedAt());

        subjectRepository.findById(dto.getSubjectId()).ifPresent(s::setSubject);
        projectGroupRepository.findById(dto.getGroupId()).ifPresent(s::setGroup);
        userRepository.findById(dto.getUserId()).ifPresent(s::setUser);
        if (dto.getAssignmentId() != null) {
            assignmentRepository.findById(dto.getAssignmentId()).ifPresent(s::setAssignment);
        }

        Submission saved = submissionRepository.save(s);

        return ResponseEntity.ok(new SubmissionDTO(
                saved.getId(),
                saved.getSubject().getId(),
                saved.getGroup() != null ? saved.getGroup().getId() : null,
                saved.getTitle(),
                saved.getDescription(),
                saved.getSubmissionUrl(),
                saved.getSubmittedAt(),
                saved.getFeedback(),
                saved.getScore(),
                saved.getUser().getId(),
                saved.getUser().getName(),
                saved.getAssignment() != null ? saved.getAssignment().getId() : null));
    }

    @PutMapping("/submissions/{id}/grade")
    @PreAuthorize("hasRole('TEACHER')")
    @Operation(summary = "Grade a submission", description = "Teacher provides score and feedback")
    public ResponseEntity<SubmissionDTO> gradeSubmission(@PathVariable Long id, @RequestBody SubmissionDTO dto) {
        Submission s = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        
        s.setScore(dto.getScore());
        s.setFeedback(dto.getFeedback());
        
        Submission saved = submissionRepository.save(s);
        
        SubmissionDTO response = new SubmissionDTO();
        response.setId(saved.getId());
        response.setSubjectId(saved.getSubject().getId());
        response.setGroupId(saved.getGroup() != null ? saved.getGroup().getId() : null);
        response.setTitle(saved.getTitle());
        response.setDescription(saved.getDescription());
        response.setSubmissionUrl(saved.getSubmissionUrl());
        response.setSubmittedAt(saved.getSubmittedAt());
        response.setFeedback(saved.getFeedback());
        response.setScore(saved.getScore());
        response.setUserId(saved.getUser().getId());
        response.setUserName(saved.getUser().getName());
        response.setAssignmentId(saved.getAssignment() != null ? saved.getAssignment().getId() : null);
        
        return ResponseEntity.ok(response);
    }

    // --- REVIEWS ---
    @PostMapping("/reviews")
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER')")
    @Operation(summary = "Create review")
    public ResponseEntity<ReviewDTO> createReview(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Review object",
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                                    {
                                      "submissionId": 1,
                                      "comments": "Good work",
                                      "rating": 4,
                                      "reviewedAt": "2026-04-08T12:00:00"
                                    }
                                    """
                            )
                    )
            )
            @RequestBody ReviewDTO dto) {

        Review r = new Review();
        r.setComments(dto.getComments());
        r.setRating(dto.getRating());
        r.setReviewedAt(dto.getReviewedAt());

        submissionRepository.findById(dto.getSubmissionId())
                .ifPresent(r::setSubmission);

        if (dto.getReviewerId() != null) {
            userRepository.findById(dto.getReviewerId())
                    .ifPresent(r::setReviewer);
        }

        Review saved = reviewRepository.save(r);

        return ResponseEntity.ok(new ReviewDTO(
                saved.getId(),
                saved.getSubmission().getId(),
                saved.getReviewer() != null ? saved.getReviewer().getId() : null,
                saved.getComments(),
                saved.getRating(),
                saved.getReviewedAt()));
    }
}