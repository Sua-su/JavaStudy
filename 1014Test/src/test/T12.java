package test;

class Time {
 private int hour; // 0 - 23
 private int minute; // 0 - 59
 private int second; // 0 - 59

 // 첫 번째 생성자
 public Time() {
  this(0, 0, 0);
 }

 // 두 번째 생성자
 public Time(int h, int m, int s) {
  setTime(h, m, s);
 }

 // 시간 설정 함수
 public void setTime(int h, int m, int s) {
     hour = ((h >= 0 && h < 24) ? h : 0);     // 시간 검증
     minute = ((m >= 0 && m < 60) ? m : 0);   // 분 검증
     second = ((s >= 0 && s < 60) ? s : 0);   // 초 검증
 }

 // “시:분:초”의 형식으로 출력
 public String toString() {
  return String.format("%02d:%02d:%02d", hour, minute, second);
 }
}

public class T12 {
 public static void main(String args[]) {
  // Time 객체를 생성하고 초기화한다.
  Time time = new Time();
  //System.out.println(time.toString());

  // 두 번째 생성자 호출
  Time time2 = new Time(13, 27, 6);
  System.out.print(time2.toString()+ ":");

  // 올바르지 않은 시간으로 설정해본다.
  Time time3 = new Time(99, 66, 77);
  System.out.print(time3.toString());
 }
}




//13:27:06:00:00:00



