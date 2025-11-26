package com.example.backserver.controller;

import com.example.backserver.model.SignalData;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@RestController
public class SignalController {

    @PostMapping("/uploadSignal")
    public Map<String, Object> uploadSignal(@RequestBody SignalData data) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(data);
            System.out.println("收到数据: " + json);  // 这里会打印完整的 JSON 字符串
        } catch (Exception e) {
            e.printStackTrace();
        }
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("message", "上传成功");
        return res;
    }
}
