package dev.priyanshu.codeforces.entity;

import java.util.List;
import lombok.Data;

@Data
public class Party {
  Integer contestId;
  List<Member> members;
  ParticipantType participantType;
  Integer teamId;
  String teamName;
  Boolean ghost;
  Integer room;
  Long startTimeSeconds;
}
