package ceb.service;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import ceb.model.Member;

public class MemberDetails implements UserDetails {
    private Member member;
    public MemberDetails(Member member) {
        this.member = member;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(member.getRole().toString()));
    }
    @Override
    public String getPassword() {
        return member.getPassword();
    }
    @Override
    public String getUsername() {
        return member.getEmail();
    }
    public String getId() {
        return member.getId();
    }
    public String getName() {
        return member.getName();
    }
    public String getGivenName() {
        return member.getGivenName();
    }
    public String getSurname() {
        return member.getSurname();
    }
    

}