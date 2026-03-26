package com.efatura.xml_engine.ubl;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;


import lombok.*;

@Getter @Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class Party {
    @XmlElement(name = "PartyIdentification",namespace = UblConstants.CAC)
    private PartyIdentification partyIdentification;
    @XmlElement(name = "PartyName",namespace = UblConstants.CAC)
    private PartyName partyName;
}
