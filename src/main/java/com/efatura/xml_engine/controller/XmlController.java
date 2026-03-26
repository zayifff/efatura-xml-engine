package com.efatura.xml_engine.controller;

import com.efatura.xml_engine.dto.XmlGenerateRequest;
import com.efatura.xml_engine.dto.XmlGenerateResponse;
import com.efatura.xml_engine.dto.XmlParseRequest;
import com.efatura.xml_engine.dto.XmlParseResponse;
import com.efatura.xml_engine.service.XmlGenerateService;
import com.efatura.xml_engine.service.XmlParseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/xml")
@RequiredArgsConstructor
public class XmlController {

    private final XmlGenerateService xmlGenerateService;
    private final XmlParseService xmlParseService;

    @PostMapping("/generate")
    public XmlGenerateResponse generateXml(@Valid @RequestBody XmlGenerateRequest xmlGenerateRequest) throws Exception{
        String xml = xmlGenerateService.generateXml(xmlGenerateRequest);
        return new XmlGenerateResponse(xml);
    }

    @PostMapping("/parse")
    public XmlParseResponse parseXml(@Valid @RequestBody XmlParseRequest xmlParseRequest) throws Exception{
        return xmlParseService.parseXml(xmlParseRequest);
    }

}
