package com.rsocket1.RSocket1.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ChartData {
    private int inputData;
    private int outputData;

    @Override
    public String toString() {
        String graphFormat=stringFormat(this.outputData);
        return String.format(graphFormat,this.inputData,"X");
    }

    protected String stringFormat(int value){
        return "%3s|%"+value+"s";
    }
}
