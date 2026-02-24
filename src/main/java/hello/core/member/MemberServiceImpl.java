package hello.core.member;

public class MemberServiceImpl implements MemberService{

    private final MemberRepository mmemberRepository = new MemoryMemberRepository();
    @Override
    public void join(Member member) {
        mmemberRepository.save(member);

    }

    @Override
    public Member findMember(Long memberId) {
        return mmemberRepository.findById(memberId);
    }
}
