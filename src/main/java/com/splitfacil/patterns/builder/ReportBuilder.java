package com.splitfacil.patterns.builder;
import java.util.*;
public class ReportBuilder {
  private final StringBuilder sb = new StringBuilder();
  public ReportBuilder header(String... cols){ sb.append(String.join(",", cols)).append("\n"); return this; }
  public ReportBuilder row(String... cols){ sb.append(String.join(",", escape(cols))).append("\n"); return this; }
  public String buildCsv(){ return sb.toString(); }
  private List<String> escape(String[] cols){
    java.util.List<String> out = new java.util.ArrayList<>();
    for(String c: cols){ if(c==null) c=""; if(c.contains(",")) c="\"" + c.replace("\"", "''") + "\""; out.add(c); }
    return out;
  }
}
