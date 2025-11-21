package kr.java.mybatis.model.mapper;

import kr.java.mybatis.model.domain.Member;
import org.apache.ibatis.annotations.Mapper;

//@Mapper <- 굳이 안해도됨 <- Spring Boot에서는 별도로 MyBatisConfig를 두지 않아서 직접 해줘야함..
//@MapperScan <- 얘가 스캔함(MyBatisConfig에서)
public interface MemberMapper {
    int insert(Member member);
    Member findByUsername(String username); // username -> 조회
}
