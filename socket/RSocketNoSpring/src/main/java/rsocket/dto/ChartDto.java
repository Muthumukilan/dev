package rsocket.dto;

public class ChartDto {
    private int input;
    private int output;

    public ChartDto() {
    }

    public ChartDto(int input, int output) {
        this.input = input;
        this.output = output;
    }

    public int getInput() {
        return input;
    }

    public void setInput(int input) {
        this.input = input;
    }

    public int getOutput() {
        return output;
    }

    public void setOutput(int output) {
        this.output = output;
    }

    @Override
    public String toString() {
        String graphFormat=getFormat(this.output);
        return String.format(graphFormat,this.input,"X");
    }

    private String getFormat(int value){
        return "%10s|%"+value+"s";
    }
}
