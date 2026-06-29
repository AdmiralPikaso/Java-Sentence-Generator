import  java.util.Scanner;
import  java.util.Random;

public class SentenceGenerator {

    private static String getPhrase(int column, int index){
        switch (column) {
            case 1:
                switch (index) {
                    case 0: return "Товарищи!";
                    case 1: return "с другой стороны";
                    case 2: return "равным образом";
                    case 3: return "Не следует, однако, забывать, что";
                    case 4: return "Таким образом";
                    case 5: return "Повседневная практика показывает, что";
                    case 6: return "Значимость этих проблем настолько очевидна, что";
                    case 7: return "Разнообразный и богатый опыт";
                    case 8: return "Задача организации, в особенности же";
                    case 9: return "Идейные соображения высшего порядка, а также";
                    default: return "";
                }
            case 2:
                switch (index) {
                    case 0: return "реализация намеченных планов";
                    case 1: return "рамки и место обучения кадров";
                    case 2: return "постоянный количественный рост и сфера нашей активности";
                    case 3: return "сложившаяся структура организации";
                    case 4: return "новая модель организационной деятельности";
                    case 5: return "дальнейшее развитие различных форм деятельности";
                    case 6: return "постоянное информационно-пропагандистское обеспечение нашей деятельности";
                    case 7: return "укрепления и развития структуры";
                    case 8: return "консультация с широким активом";
                    case 9: return "начало повседневной работы по формированию позиции";
                    default: return "";
                }
            case 3:
                switch (index) {
                    case 0: return "играет важную роль в формировании";
                    case 1: return "требуют от нас анализа";
                    case 2: return "требуют определения и уточнения";
                    case 3: return "способствуют подготовке и реализации";
                    case 4: return "обеспечивает широкому кругу специалистов) участие в формировании";
                    case 5: return "позволяет выполнить важные задания по разработке";
                    case 6: return "в значительной степени обусловливает создание";
                    case 7: return "позволяет оценить значение";
                    case 8: return "представляет собой интересный эксперимент проверки";
                    case 9: return "влечет за собой процесс внедрения и модернизации";
                    default: return "";
                }
            case 4:
                switch (index) {
                    case 0: return "существующих финансовых и административных условий";
                    case 1: return "дальнейших направлений развития";
                    case 2: return "системы массового участия";
                    case 3: return "позиций, занимаемых участниками в отношении поставленных задач";
                    case 4: return "новых предложений";
                    case 5: return "направлений прогрессивного развития";
                    case 6: return "системы обучения кадров, соответствующей насущным потребностям";
                    case 7: return "соответствующий условий активизации";
                    case 8: return "модели развития";
                    case 9: return "форм воздействия";
                    default: return "";
                }
            default: return "";
        }
    }


    public static  void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Введите количество предложений:");
        int count = scanner.nextInt();

        if (count <= 0){
            System.out.println("Количество предложений должно быть положительным числом");
            scanner.close();
            return;
        }

        System.out.println("Сгенерированные предложения:");

        for (int i = 0; i< count; i++){
            int idx1 = random.nextInt(10);
            int idx2 = random.nextInt(10);
            int idx3 = random.nextInt(10);
            int idx4 = random.nextInt(10);

            String part1 = getPhrase(1, idx1);
            String part2 = getPhrase(2, idx2);
            String part3 = getPhrase(3, idx3);
            String part4 = getPhrase(4, idx4);

            String sentence = part1 + " " + part2 + " " + part3 + " " + part4;

            System.out.println((i+1) + ". " + sentence);

        }

        scanner.close();
    }
}
