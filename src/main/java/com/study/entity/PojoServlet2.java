package com.study.entity;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.study.servlet.HelloServlet;
import com.study.util.MyUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@WebServlet("/pojo2")
public class PojoServlet2 extends HelloServlet {
    // get 요청 시 Profile 객체들이 3개 담긴 리스트를
    // 응답하는 코드를 작성해주세요.

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MyUtils.setJson(resp);

        List<Profile> profile = List.of(
                new Profile("고길동", 54, "goroad@sample.com"),
                new Profile("둘리", 200000000, "dorri@sample.com"),
                new Profile("도우너", 10, "Iluvdougnut@sample.com")
        );

        String json = objectMapper.writeValueAsString(profile);

        PrintWriter writer = resp.getWriter();

        writer.write(json);
    }

    
    /*
        (서버의 데이터를)
        GET - 조회, 읽기
        -> get 요청은 body가 존재하지 않는다.
        브라우저에서 주소치고 들어가는 건 get 요청
        ----------------------
        -> 아래의 요청 메서드들은 요청 body가 존재함
        POST - 추가
        PUT, PATCH - 수정
        DELETE - 삭제
     */
    // 터미널에서 curl로 http 요청을 할 수 있다(windows, mac os)
    // -> 번거로우나, postman을 소프트웨어를 사용


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MyUtils.setJson(resp);

        // 요청객체의 body에 Json을 java Profile 객체로 변환
        BufferedReader reader = req.getReader(); // body 데이터 읽어오기
        com.study.entity.Profile profile = objectMapper.readValue(reader, Profile.class);

        System.out.println("요청에서 보낸 객체 : " + profile);

        PrintWriter writer = resp.getWriter();

        String json = objectMapper.writer().writeValueAsString(Map.of("success", "객체생성 완료"));
        writer.write(json);
    }
}
