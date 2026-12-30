package ch08;

// 첫달에 1원을 받고 매달 두배씩 받을 때
// 3년째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args){
        long salary = 1; //월급 int로 표시하면 21억까지밖에 안나와서 long으로 수정

        for(int month = 1; month < 36; month++){ // 0부터 시작해야 할지 숫자 헷갈리면 일단 해보고 내역보고 수정하면 됨
            salary *= 2;
            System.out.println(month + "개월차 급여: " + salary);
        }

        System.out.println("3년째의 급여: " + salary);
    }
}
