package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.MemberDTO;
import com.library.librarymanagementsystem.model.Member;
import com.library.librarymanagementsystem.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "*")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // ADD MEMBER
    @PostMapping
    public ApiResponse<MemberDTO> addMember(@RequestBody Member member) {

        Member saved = memberService.addMember(member);

        return new ApiResponse<>(
                "Member added successfully",
                convertToDTO(saved),
                true
        );
    }

    // GET ALL MEMBERS
    @GetMapping
    public ApiResponse<List<MemberDTO>> getAllMembers() {

        List<MemberDTO> members = memberService.getAllMembers()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        return new ApiResponse<>(
                "Members fetched successfully",
                members,
                true
        );
    }

    // GET MEMBER BY ID
    @GetMapping("/{id}")
    public ApiResponse<MemberDTO> getMemberById(@PathVariable Long id) {

        Member member = memberService.getMemberById(id);

        return new ApiResponse<>(
                "Member fetched successfully",
                convertToDTO(member),
                true
        );
    }

    // DELETE MEMBER
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteMember(@PathVariable Long id) {

        memberService.deleteMember(id);

        return new ApiResponse<>(
                "Member deleted successfully",
                "Deleted",
                true
        );
    }

    // ==========================
    // ENTITY → DTO CONVERTER
    // ==========================
    private MemberDTO convertToDTO(Member member) {

        MemberDTO dto = new MemberDTO();

        dto.setId(member.getId());
        dto.setName(member.getName());
        dto.setEmail(member.getEmail());
        dto.setPhone(member.getPhone());

        return dto;
    }
}