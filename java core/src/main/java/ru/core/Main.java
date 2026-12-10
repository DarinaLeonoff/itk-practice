package ru.core;

public class Main {

        public static void main(String[] args) {
            CustomStringBuilder sb = new CustomStringBuilder("Hello");

            sb.append(" World");
            System.out.println(sb);
            sb.append(null);
            System.out.println(sb);
            sb.reverse();
            System.out.println(sb);
            sb.delete(0, 5);

            System.out.println(sb);

            sb.undo();
            System.out.println(sb);

            sb.undo();
            System.out.println(sb);

            sb.undo();
            System.out.println(sb);

            //empty history
            sb.undo();
            System.out.println(sb);
        }
}
