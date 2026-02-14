package dev.priyanshu.codeforces.entity;

import lombok.Data;

@Data
public class User {
  String handle;
  String email;
  String vkId;
  String openId;
  String firstName;
  String lastName;
  String country;
  String city;
  String organization;
  Integer contribution;
  String rank;
  Integer rating;
  String maxRank;
  Integer maxRating;
  Long lastOnlineTimeSeconds;
  Long registrationTimeSeconds;
  Long friendOfCount;
  String avatar;
  String titlePhoto;
}
