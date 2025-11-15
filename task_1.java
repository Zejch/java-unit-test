@Test
public void checkIsAdultWhenAgeIsMoreThan18True() {
    Program program = new Program();
    boolean isAdult = program.checkIsAdult(19);
	assertEquals("Ошибка! Возраст больше 18-ти, а пишед фэйлд! Ахтунг!", true, isAdult); // Напиши код здесь
}