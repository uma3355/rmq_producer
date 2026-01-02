package com.rmq.exchange.deploymentid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class controller {

    @Autowired
    RmqProducer RmqProducer;
    @GetMapping("/send")
    public String send(@RequestParam String value) {
        RmqProducer.sendMessage("test", value);
        return "success";
    }


    @GetMapping("/send/loadTest")
    public String send(@RequestParam String value, @RequestParam int n) {
        for(int i=0;i<n;i++){
            RmqProducer.sendMessage("jms.input.queue", value);
        }

        return "success";
    }

}
