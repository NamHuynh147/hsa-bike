package ceb.service;

import ceb.model.Member;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ceb.model.MemberRepository;


@Service
public class MemberDetailsService implements UserDetailsService {
    @Autowired
    private MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        Member member = memberRepository.findByEmail(username);
        if(member == null) return null;
        //return User.withUsername(member.getEmail()).password(member.getPassword())
        //  .authorities(List.of(new SimpleGrantedAuthority(member.getRole().toString()))).build();
        return new MemberDetails(member);
    }
}
