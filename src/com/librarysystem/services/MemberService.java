package com.librarysystem.services;

import com.librarysystem.exceptions.ItemNotFoundException;
import com.librarysystem.models.Member;
import com.librarysystem.utils.CSVHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MemberService {
    private Map<String, Member> membersMap;

    public MemberService() {
        membersMap = new HashMap<>();
        loadMembers();
    }

    private void loadMembers() {
        List<Member> members = CSVHandler.readMembers();
        for (Member m : members) {
            membersMap.put(m.getId(), m);
        }
    }

    private void saveMembers() {
        CSVHandler.writeMembers(membersMap.values().stream().collect(Collectors.toList()));
    }

    public void addMember(Member member) {
        if (membersMap.containsKey(member.getId())) {
            System.out.println("Member with this ID already exists.");
            return;
        }
        membersMap.put(member.getId(), member);
        saveMembers();
        System.out.println("Member added successfully.");
    }

    public Member getMemberById(String id) throws ItemNotFoundException {
        Member member = membersMap.get(id);
        if (member == null) {
            throw new ItemNotFoundException("Member not found with ID: " + id);
        }
        return member;
    }

    public List<Member> getAllMembers() {
        return membersMap.values().stream().collect(Collectors.toList());
    }
}
