package com.example.rutinagym;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;


public class RutinasGimnasioRepository implements Repository {

        // Creación del mapa para almacenar las rutinas por grupo
        private Map<Integer, List<Ejercicio>> rutinasPorGrupo = new HashMap<>();

        public RutinasGimnasioRepository() {
                // Llenar el mapa con las rutinas por grupo
                llenarRutinas();
        }

        private void llenarRutinas() {
                // Rutina para Espalda y Bíceps (grupo 1)
                List<Ejercicio> rutinaEspaldaBiceps = new ArrayList<>();
                rutinaEspaldaBiceps.add(new Ejercicio(
                        101, "Dominadas", "Espalda", 12, 3, 60, 1,
                        "Ejercicio completo que trabaja varios músculos de la espalda superior e inferior. \n" +
                                "\tPaso 1: Agarra la barra con las manos más anchas que los hombros y cuelga libremente. \n" +
                                "\tPaso 2: Tira de tu cuerpo hacia arriba hasta que la barbilla pase la barra. \n" +
                                "\tPaso 3: Baja lentamente a la posición inicial y repite."
                ));
                rutinaEspaldaBiceps.add(new Ejercicio(
                        102, "Remo con barra", "Espalda", 12, 3, 60, 1,
                        "Ejercicio enfocado en la espalda media. \n" +
                                "\tPaso 1: Con los pies a la anchura de los hombros, inclínate hacia adelante desde las caderas, manteniendo la espalda recta. \n" +
                                "\tPaso 2: Sujeta la barra con ambas manos y rema la barra hacia tu abdomen. \n" +
                                "\tPaso 3: Extiende los brazos y repite el movimiento controladamente."
                ));
                rutinaEspaldaBiceps.add(new Ejercicio(
                        103, "Peso muerto", "Espalda", 12, 3, 60, 1,
                        "Fortalece la espalda baja y mejora el agarre. \n" +
                                "\tPaso 1: Colócate de pie, con la barra frente a tus pies. \n" +
                                "\tPaso 2: Agáchate y agarra la barra con un agarre firme. \n" +
                                "\tPaso 3: Levanta la barra manteniendo la espalda recta y las piernas firmes hasta quedar completamente erguido. \n" +
                                "\tPaso 4: Baja la barra al suelo controladamente y repite."
                ));
                rutinaEspaldaBiceps.add(new Ejercicio(
                        104, "Curl de bíceps con barra", "Bíceps", 12, 3, 60, 1,
                        "Ejercicio clásico para el desarrollo del bíceps. \n" +
                                "\tPaso 1: Sostén la barra con un agarre de manos a la anchura de los hombros. \n" +
                                "\tPaso 2: Levanta la barra hacia tus hombros sin mover los codos de su posición. \n" +
                                "\tPaso 3: Baja la barra lentamente a la posición inicial y repite."
                ));
                rutinaEspaldaBiceps.add(new Ejercicio(
                        105, "Curl martillo", "Bíceps", 12, 3, 60, 1,
                        "Variedad del curl que se enfoca más en los músculos braquial y braquiorradial. \n" +
                                "\tPaso 1: Sujeta dos mancuernas con un agarre neutro (palmas hacia el cuerpo). \n" +
                                "\tPaso 2: Levanta las mancuernas hacia los hombros manteniendo la posición de las palmas. \n" +
                                "\tPaso 3: Baja las mancuernas controladamente hasta la posición inicial y repite."
                ));
                rutinaEspaldaBiceps.add(new Ejercicio(
                        106, "Pull-ups", "Espalda", 12, 3, 60, 1,
                        "Variante de las dominadas que emplea un agarre más estrecho y puede enfocar más los bíceps. \n" +
                                "\tPaso 1: Agarra la barra con las manos más juntas que el ancho de los hombros. \n" +
                                "\tPaso 2: Eleva tu cuerpo hasta que la barbilla sobrepase la barra. \n" +
                                "\tPaso 3: Baja lentamente a la posición inicial y repite."
                ));

                rutinaEspaldaBiceps.add(new Ejercicio(
                        107, "Remo en máquina", "Espalda", 12, 3, 60, 1,
                        "Permite un trabajo de espalda controlado y seguro usando una máquina específica. \n" +
                                "\tPaso 1: Siéntate en la máquina y sujeta las asas. \n" +
                                "\tPaso 2: Tira de las asas hacia tu torso, manteniendo la espalda recta. \n" +
                                "\tPaso 3: Extiende los brazos completamente y repite el movimiento."
                ));

                rutinaEspaldaBiceps.add(new Ejercicio(
                        108, "Curl de bíceps con mancuernas", "Bíceps", 12, 3, 60, 1,
                        "Trabaja cada bíceps de forma independiente y permite un rango de movimiento natural. \n" +
                                "\tPaso 1: Sostén una mancuerna en cada mano a los lados del cuerpo. \n" +
                                "\tPaso 2: Flexiona los codos y sube las mancuernas hacia los hombros sin mover los hombros. \n" +
                                "\tPaso 3: Baja las mancuernas controladamente a la posición inicial y repite."
                ));

                rutinaEspaldaBiceps.add(new Ejercicio(
                        109, "Polea alta para espalda", "Espalda", 12, 3, 60, 1,
                        "Enfoca los músculos dorsales utilizando una máquina de polea. \n" +
                                "\tPaso 1: Agarra la barra de la polea con las manos más anchas que los hombros. \n" +
                                "\tPaso 2: Tira de la barra hacia abajo hasta la altura del pecho mientras reduces los codos a los lados. \n" +
                                "\tPaso 3: Deja que la barra suba lentamente de vuelta a la posición inicial mientras controlas el movimiento."
                ));

                rutinaEspaldaBiceps.add(new Ejercicio(
                        110, "Flexiones en barra", "Bíceps", 12, 3, 60, 1,
                        "Ejercicio enfocado en los bíceps utilizando una barra fija para realizar flexiones. \n" +
                                "\tPaso 1: Sujeta firmemente la barra con ambas manos. \n" +
                                "\tPaso 2: Realiza una flexión completa del bíceps hasta que los antebrazos toquen la barra. \n" +
                                "\tPaso 3: Baja lentamente hasta la posición inicial y repite el movimiento."
                ));

                rutinaEspaldaBiceps.add(new Ejercicio(
                        111, "Hiperextensiones", "Espalda", 12, 3, 60, 1,
                        "Mejora la resistencia y fortaleza de la espalda baja, ideal para prevenir lesiones. \n" +
                                "\tPaso 1: Ajusta la máquina de hiperextensiones para tu altura y colócate de forma que tus pies estén asegurados. \n" +
                                "\tPaso 2: Baja el torso hacia adelante desde las caderas hasta que tu cuerpo forme un ángulo de casi 90 grados. \n" +
                                "\tPaso 3: Eleva tu torso de nuevo a la posición inicial, usando los músculos de la espalda baja."
                ));

                rutinaEspaldaBiceps.add(new Ejercicio(
                        112, "Curl de bíceps concentrado", "Bíceps", 12, 3, 60, 1,
                        "Aísla el bíceps para un trabajo intensivo del músculo. \n" +
                                "\tPaso 1: Siéntate en un banco con una mancuerna en una mano y el brazo apoyado contra tu pierna interior. \n" +
                                "\tPaso 2: Levanta la mancuerna hacia el pecho realizando una flexión de bíceps. \n" +
                                "\tPaso 3: Baja la mancuerna lentamente hasta la posición inicial y repite. Cambia de brazo tras completar todas las repeticiones."
                ));
                rutinasPorGrupo.put(1, rutinaEspaldaBiceps);

                // Rutina para Pecho y Tríceps (grupo 2)
                List<Ejercicio> rutinaPechoTriceps = new ArrayList<>();
                rutinaPechoTriceps.add(new Ejercicio(
                        201, "Press de banca", "Pecho", 12, 3, 60, 2,
                        "Ejercicio fundamental para el desarrollo del pecho. \n" +
                                "\tPaso 1: Recuéstate en el banco y sujeta la barra con las manos más anchas que los hombros. \n" +
                                "\tPaso 2: Despega la barra y baja lentamente hasta tu pecho. \n" +
                                "\tPaso 3: Empuja la barra hacia arriba hasta extender completamente los brazos."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        202, "Fondos", "Pecho", 12, 3, 60, 2,
                        "Ejercicio que enfoca pecho e involucra tríceps y deltoides. \n" +
                                "\tPaso 1: Colócate entre las paralelas con las manos firmemente apoyadas. \n" +
                                "\tPaso 2: Desciende controladamente manteniendo el cuerpo ligeramente inclinado hacia adelante. \n" +
                                "\tPaso 3: Empuja hacia arriba hasta extender los brazos, manteniendo la inclinación."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        203, "Press de banca inclinado", "Pecho", 12, 3, 60, 2,
                        "Trabaja la parte superior del pecho. \n" +
                                "\tPaso 1: Ajusta el banco a un ángulo de 30 a 45 grados. \n" +
                                "\tPaso 2: Sujeta la barra con un agarre amplio y despega la barra. \n" +
                                "\tPaso 3: Baja la barra hasta el pecho y luego empuja hacia arriba extendiendo completamente los brazos."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        204, "Press de tríceps con barra (Agarre cerrado)", "Tríceps", 12, 3, 60, 2,
                        "Enfoca los tríceps y la parte inferior del pecho. \n" +
                                "\tPaso 1: Recuéstate en el banco y sujeta la barra con un agarre cerrado. \n" +
                                "\tPaso 2: Despega la barra y baja lentamente hasta la parte baja del pecho. \n" +
                                "\tPaso 3: Empuja la barra hacia arriba hasta extender completamente los brazos."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        205, "Press francés", "Tríceps", 12, 3, 60, 2,
                        "Ejercicio de aislamiento para tríceps. \n" +
                                "\tPaso 1: Recuéstate en el banco con una barra o mancuerna. \n" +
                                "\tPaso 2: Levanta el peso sobre la cabeza con los brazos extendidos. \n" +
                                "\tPaso 3: Baja el peso detrás de la cabeza manteniendo los codos fijos. \n" +
                                "\tPaso 4: Extiende los brazos para levantar el peso."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        206, "Aperturas con mancuernas", "Pecho", 12, 3, 60, 2,
                        "Ideal para definir y separar las fibras del pecho. \n" +
                                "\tPaso 1: Recuéstate en el banco con una mancuerna en cada mano. \n" +
                                "\tPaso 2: Extiende los brazos por encima del pecho con las palmas enfrentadas. \n" +
                                "\tPaso 3: Abre los brazos en un arco amplio hasta que estén a nivel del banco. \n" +
                                "\tPaso 4: Cierra los brazos de la misma manera, volviendo a la posición inicial."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        207, "Extensiones de tríceps en polea alta", "Tríceps", 12, 3, 60, 2,
                        "Ejercicio de aislamiento que utiliza la polea para un movimiento suave y constante. \n" +
                                "\tPaso 1: Colócate frente a la máquina de polea alta con un agarre en pronación. \n" +
                                "\tPaso 2: Inclina ligeramente el cuerpo hacia adelante, agarra la barra o cuerda y extiende los brazos hacia abajo. \n" +
                                "\tPaso 3: Permite que tus brazos vuelvan lentamente a la posición inicial bajo control."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        208, "Pull-over con mancuerna", "Pecho", 12, 3, 60, 2,
                        "Este ejercicio trabaja el pecho y los músculos del serrato. \n" +
                                "\tPaso 1: Recuéstate en un banco sosteniendo una mancuerna con ambas manos sobre el pecho. \n" +
                                "\tPaso 2: Manteniendo los brazos rectos, mueve la mancuerna hacia atrás sobre la cabeza. \n" +
                                "\tPaso 3: Lleva la mancuerna de regreso a la posición inicial por encima del pecho."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        209, "Fondos entre bancos", "Tríceps", 12, 3, 60, 2,
                        "Ejercicio específico para tríceps que también trabaja el core. \n" +
                                "\tPaso 1: Coloca dos bancos paralelos uno frente al otro a una distancia adecuada. \n" +
                                "\tPaso 2: Apoya las manos en un banco y los pies en el otro. \n" +
                                "\tPaso 3: Desciende tu cuerpo flexionando los codos hasta que formen un ángulo de 90 grados. \n" +
                                "\tPaso 4: Empuja hacia arriba hasta extender los brazos."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        210, "Flexiones en suelo", "Pecho", 12, 3, 60, 2,
                        "Ejercicio clásico de peso corporal para el pecho. \n" +
                                "\tPaso 1: Colócate en posición de plancha con las manos al ancho de los hombros. \n" +
                                "\tPaso 2: Baja tu cuerpo hasta que tu pecho casi toque el suelo. \n" +
                                "\tPaso 3: Empuja hacia arriba hasta extender completamente los brazos."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        211, "Patada de tríceps", "Tríceps", 12, 3, 60, 2,
                        "Ejercicio para aislamiento de tríceps. \n" +
                                "\tPaso 1: Inclínate hacia adelante con una mancuerna en una mano, apoyado en un banco con la otra mano. \n" +
                                "\tPaso 2: Mantén tu codo fijo y extiende el brazo hacia atrás hasta que esté completamente recto. \n" +
                                "\tPaso 3: Vuelve a la posición inicial controladamente."
                ));

                rutinaPechoTriceps.add(new Ejercicio(
                        212, "Pull-over en polea alta", "Pecho", 12, 3, 60, 2,
                        "Trabaja los músculos pectorales y dorsales. \n" +
                                "\tPaso 1: Colócate de rodillas frente a la polea alta con un agarre en pronación. \n" +
                                "\tPaso 2: Tira de la barra hacia abajo y hacia tu cintura, manteniendo los brazos extendidos. \n" +
                                "\tPaso 3: Vuelve lentamente a la posición inicial controlando el movimiento."
                ));

                rutinasPorGrupo.put(2, rutinaPechoTriceps);


                // Rutina para Pierna Completa (grupo 3)
                List<Ejercicio> rutinaPiernaCompleta = new ArrayList<>();
                rutinaPiernaCompleta.add(new Ejercicio(
                        301, "Sentadillas", "Piernas", 12, 3, 60, 3,
                        "Ejercicio fundamental para fortalecer toda la parte inferior del cuerpo. \n" +
                                "\tPaso 1: Colócate de pie con los pies a la anchura de los hombros. \n" +
                                "\tPaso 2: Baja el cuerpo doblando las rodillas, mantén la espalda recta y baja hasta que los muslos estén paralelos al suelo. \n" +
                                "\tPaso 3: Vuelve a la posición inicial empujando a través de los talones."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        302, "Prensa de piernas", "Piernas", 12, 3, 60, 3,
                        "Centra el trabajo en cuádriceps, glúteos y músculos isquiotibiales. \n" +
                                "\tPaso 1: Siéntate en la máquina de prensa y coloca los pies sobre la plataforma a la anchura de los hombros. \n" +
                                "\tPaso 2: Empuja la plataforma hasta que las piernas estén casi completamente extendidas. \n" +
                                "\tPaso 3: Baja lentamente hasta que tus rodillas estén en ángulo recto."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        303, "Zancadas", "Piernas", 12, 3, 60, 3,
                        "Excelente para trabajar la coordinación y la fuerza de las piernas. \n" +
                                "\tPaso 1: De pie, da un paso adelante con una pierna y baja el cuerpo hasta que la rodilla trasera casi toque el suelo. \n" +
                                "\tPaso 2: La pierna delantera debe formar un ángulo de 90 grados en la rodilla. \n" +
                                "\tPaso 3: Empuja hacia arriba y regresa a la posición inicial. Repite alternando las piernas."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        304, "Extensiones de cuádriceps", "Piernas", 12, 3, 60, 3,
                        "Ejercicio de aislamiento para cuádriceps. \n" +
                                "\tPaso 1: Siéntate en la máquina de extensiones y coloca los tobillos detrás de la barra acolchada. \n" +
                                "\tPaso 2: Extiende las piernas completamente y apunta a contraer los cuádriceps al final del movimiento. \n" +
                                "\tPaso 3: Baja el peso controladamente a la posición inicial."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        305, "Flexiones de piernas", "Piernas", 12, 3, 60, 3,
                        "Trabaja los músculos isquiotibiales. \n" +
                                "\tPaso 1: Acuéstate boca abajo en la máquina de curl de piernas y coloca los pies debajo del rodillo. \n" +
                                "\tPaso 2: Flexiona las piernas y lleva los talones hacia los glúteos. \n" +
                                "\tPaso 3: Vuelve a la posición inicial de manera controlada."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        306, "Peso muerto rumano", "Piernas", 12, 3, 60, 3,
                        "Enfocado en isquiotibiales y glúteos. \n" +
                                "\tPaso 1: De pie, sostén una barra con ambas manos frente a ti. \n" +
                                "\tPaso 2: Mantén las piernas semi-flexionadas, inclina el torso hacia adelante manteniendo la espalda recta. \n" +
                                "\tPaso 3: Baja la barra cerca de tus pies y luego levanta el torso para volver a la posición inicial."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        307, "Elevación de talones", "Pantorrillas", 12, 3, 60, 3,
                        "Fortalece las pantorrillas. \n" +
                                "\tPaso 1: De pie, levanta los talones hasta que estés de puntillas. \n" +
                                "\tPaso 2: Mantén la posición brevemente y luego baja lentamente hasta que los talones toquen el suelo."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        308, "Peso muerto sumo", "Piernas", 12, 3, 60, 3,
                        "Variante del peso muerto que permite un mayor enfoque en los aductores y glúteos. \n" +
                                "\tPaso 1: De pie, con las piernas más anchas que los hombros y los pies apuntando hacia afuera, agarra la barra. \n" +
                                "\tPaso 2: Mantén la espalda recta, levanta la barra manteniendo el peso en los talones. \n" +
                                "\tPaso 3: Baja la barra al suelo controladamente."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        309, "Curl femoral", "Piernas", 12, 3, 60, 3,
                        "Específico para fortalecer isquiotibiales. \n" +
                                "\tPaso 1: Acuéstate boca abajo en la máquina de curl femoral. \n" +
                                "\tPaso 2: Flexiona las rodillas y lleva los talones hacia los glúteos. \n" +
                                "\tPaso 3: Baja las piernas lentamente a la posición inicial."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        310, "Elevación de talones sentado", "Pantorrillas", 12, 3, 60, 3,
                        "Trabaja las pantorrillas bajo una variante que aísla más el músculo. \n" +
                                "\tPaso 1: Siéntate en la máquina con los pies sobre la plataforma y los muslos bajo el almohadillado. \n" +
                                "\tPaso 2: Levanta los talones lo más alto posible. \n" +
                                "\tPaso 3: Baja los talones hasta la posición inicial controladamente."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        311, "Sentadilla frontal", "Piernas", 12, 3, 60, 3,
                        "Variante de la sentadilla que coloca más énfasis en el cuádriceps y la parte superior del torso. \n" +
                                "\tPaso 1: Posiciona la barra sobre los deltoides anteriores, cruzando los brazos para sostenerla. \n" +
                                "\tPaso 2: Realiza una sentadilla bajando hasta que los muslos estén paralelos al suelo. \n" +
                                "\tPaso 3: Vuelve a la posición inicial empujando fuerte con tus piernas."
                ));

                rutinaPiernaCompleta.add(new Ejercicio(
                        312, "Zancadas laterales", "Piernas", 12, 3, 60, 3,
                        "Trabaja los aductores y abductores de las piernas a través de un movimiento lateral. \n" +
                                "\tPaso 1: De pie, con los pies juntos, da un paso grande hacia un lado. \n" +
                                "\tPaso 2: Dobla la rodilla del pie que se movió hasta formar un ángulo de 90 grados, manteniendo el otro pie fijo. \n" +
                                "\tPaso 3: Empuja de nuevo al centro y repite hacia el otro lado."
                ));

                rutinasPorGrupo.put(3, rutinaPiernaCompleta);

                // Rutina para Hombro y Brazo (grupo 4)
                List<Ejercicio> rutinaHombroBrazo = new ArrayList<>();
                rutinaHombroBrazo.add(new Ejercicio(
                        401, "Press militar", "Hombros", 12, 3, 60, 4,
                        "Ejercicio comprensivo para los músculos del hombro. \n" +
                                "\tPaso 1: Siéntate o quédate de pie con la barra a la altura del pecho. \n" +
                                "\tPaso 2: Levanta la barra sobre la cabeza hasta extender completamente los brazos. \n" +
                                "\tPaso 3: Baja la barra controladamente hasta el inicio."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        402, "Elevaciones laterales", "Hombros", 12, 3, 60, 4,
                        "Trabaja los deltoides medios. \n" +
                                "\tPaso 1: De pie con una mancuerna en cada mano al lado del cuerpo. \n" +
                                "\tPaso 2: Levanta los brazos a los lados hasta que estén paralelos al suelo, con los codos ligeramente flexionados. \n" +
                                "\tPaso 3: Baja las mancuernas lentamente a la posición inicial."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        403, "Pájaros", "Hombros", 12, 3, 60, 4,
                        "Enfoca los deltoides posteriores. \n" +
                                "\tPaso 1: Inclínate hacia adelante desde las caderas con una mancuerna en cada mano. \n" +
                                "\tPaso 2: Levanta los brazos hacia los lados hasta que estén a nivel del hombro, manteniendo los codos flexionados. \n" +
                                "\tPaso 3: Baja las mancuernas lentamente."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        404, "Curl de bíceps con barra Z", "Bíceps", 12, 3, 60, 4,
                        "Ideal para aislar mejor los bíceps y reducir la tensión en las muñecas. \n" +
                                "\tPaso 1: Sujeta la barra Z con un agarre cómodo. \n" +
                                "\tPaso 2: Curl la barra hacia tus hombros de manera controlada. \n" +
                                "\tPaso 3: Baja la barra lentamente a la posición inicial."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        405, "Elevaciones frontales", "Hombros", 12, 3, 60, 4,
                        "Trabaja los deltoides frontales. \n" +
                                "\tPaso 1: De pie con las mancuernas delante del cuerpo. \n" +
                                "\tPaso 2: Levanta las mancuernas hacia adelante hasta que los brazos estén horizontales. \n" +
                                "\tPaso 3: Baja las mancuernas lentamente hasta la posición inicial."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        406, "Press Arnold", "Hombros", 12, 3, 60, 4,
                        "Combina rotación y press para trabajar varios aspectos del deltoides. \n" +
                                "\tPaso 1: Comienza con las mancuernas frente a tu pecho, palmas hacia ti. \n" +
                                "\tPaso 2: A medida que levantas las mancuernas, rota las palmas hasta que miren hacia fuera. \n" +
                                "\tPaso 3: Extiende los brazos completamente, luego vuelve a la posición inicial rotando las palmas hacia ti."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        407, "Curl de bíceps con polea", "Bíceps", 12, 3, 60, 4,
                        "Utiliza la resistencia constante de la polea para un estímulo uniforme. \n" +
                                "\tPaso 1: Sujeta la barra o cuerda de la polea baja. \n" +
                                "\tPaso 2: Realiza un curl, manteniendo los codos fijos. \n" +
                                "\tPaso 3: Baja la barra lentamente hasta la posición inicial."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        408, "Encogimientos de hombros", "Hombros", 12, 3, 60, 4,
                        "Trabaja los trapecios y la parte superior de los hombros. \n" +
                                "\tPaso 1: De pie con mancuernas en ambas manos al lado del cuerpo. \n" +
                                "\tPaso 2: Levanta los hombros hacia las orejas en un movimiento de encogimiento. \n" +
                                "\tPaso 3: Baja los hombros lentamente a la posición inicial."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        409, "Curl de bíceps con mancuernas", "Bíceps", 12, 3, 60, 4,
                        "Ejercicio clásico que permite trabajar alternadamente cada brazo. \n" +
                                "\tPaso 1: De pie con una mancuerna en cada mano. \n" +
                                "\tPaso 2: Curl una mancuerna hacia tu hombro mientras mantienes el otro brazo quieto. \n" +
                                "\tPaso 3: Baja la mancuerna lentamente y repite con el otro brazo."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        410, "Press tras nuca", "Hombros", 12, 3, 60, 4,
                        "Ejercicio avanzado para hombros que requiere precaución para evitar lesiones. \n" +
                                "\tPaso 1: Sentado o de pie, sostén una barra con las manos más anchas que los hombros detrás de tu nuca. \n" +
                                "\tPaso 2: Levanta la barra sobre la cabeza hasta que los brazos estén completamente extendidos. \n" +
                                "\tPaso 3: Baja la barra controladamente hasta la nuca."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        411, "Tríceps en polea alta", "Tríceps", 12, 3, 60, 4,
                        "Ejercicio que ofrece tensión constante en los tríceps. \n" +
                                "\tPaso 1: Colócate de pie frente a la polea alta con una cuerda o barra. \n" +
                                "\tPaso 2: Tira de la cuerda hacia abajo extendiendo completamente los brazos. \n" +
                                "\tPaso 3: Deja que los brazos vuelvan lentamente a la posición inicial."
                ));

                rutinaHombroBrazo.add(new Ejercicio(
                        412, "Elevaciones posteriores", "Hombros", 12, 3, 60, 4,
                        "Ejercicio específico para los deltoides posteriores, esencial para un desarrollo equilibrado del hombro. \n" +
                                "\tPaso 1: Inclínate hacia adelante desde las caderas con mancuernas en ambas manos. \n" +
                                "\tPaso 2: Levanta las mancuernas hacia atrás hasta que estén a nivel del hombro, con los codos ligeramente flexionados. \n" +
                                "\tPaso 3: Baja las mancuernas lentamente a la posición inicial."
                ));

                rutinasPorGrupo.put(4, rutinaHombroBrazo);

                // Rutina para Cardio y Abdominales (grupo 5)
                List<Ejercicio> rutinaCardioAbs = new ArrayList<>();
                rutinaCardioAbs.add(new Ejercicio(
                        501, "Carrera en cinta", "Cardio", 20, 5, 60, 5,
                        "Ideal para mejorar la resistencia cardiovascular. \n" +
                                "\tPaso 1: Sube a la cinta y selecciona la velocidad deseada. \n" +
                                "\tPaso 2: Comienza a correr manteniendo un ritmo constante. \n" +
                                "\tPaso 3: Continúa durante el tiempo establecido, ajustando la velocidad según necesidad."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        502, "Plancha", "Abdominales", 30, 3, 60, 5,
                        "Fortalece el core y estabiliza los abdominales. \n" +
                                "\tPaso 1: Colócate boca abajo apoyándote en los antebrazos y las puntas de los pies. \n" +
                                "\tPaso 2: Mantén el cuerpo recto como una tabla, evitando elevar o bajar las caderas. \n" +
                                "\tPaso 3: Sostén esta posición durante el tiempo establecido sin dejar que tu forma se deteriore."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        503, "Carrera en elíptica", "Cardio", 20, 5, 60, 5,
                        "Ejercicio de bajo impacto que protege las articulaciones. \n" +
                                "\tPaso 1: Sube a la máquina y agarra los manubrios. \n" +
                                "\tPaso 2: Comienza a moverte en un movimiento elíptico, alternando las piernas y los brazos. \n" +
                                "\tPaso 3: Continúa a un ritmo constante durante el tiempo establecido."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        504, "Elevación de piernas colgado", "Abdominales", 15, 3, 60, 5,
                        "Ejercicio intenso que trabaja los músculos abdominales inferiores. \n" +
                                "\tPaso 1: Cuelga de una barra con las manos al ancho de los hombros. \n" +
                                "\tPaso 2: Levanta las piernas rectas hasta que estén en horizontal con el suelo. \n" +
                                "\tPaso 3: Baja las piernas lentamente de vuelta a la posición inicial."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        505, "Saltos de cuerda", "Cardio", 100, 3, 60, 5,
                        "Excelente ejercicio para la coordinación y la agilidad. \n" +
                                "\tPaso 1: Agarra los mangos de la cuerda con cada mano. \n" +
                                "\tPaso 2: Gira la cuerda sobre tu cabeza y salta para que pase por debajo de los pies. \n" +
                                "\tPaso 3: Continúa saltando y mantén un ritmo constante."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        506, "Crunch abdominal", "Abdominales", 20, 3, 60, 5,
                        "Enfoca los músculos abdominales superiores. \n" +
                                "\tPaso 1: Recuéstate boca arriba con las rodillas dobladas y los pies en el suelo. \n" +
                                "\tPaso 2: Levanta la parte superior del cuerpo hacia las rodillas, manteniendo el cuello en posición neutral. \n" +
                                "\tPaso 3: Baja lentamente a la posición inicial."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        507, "Máquina de remo", "Cardio", 15, 3, 60, 5,
                        "Mejora la resistencia y trabaja tanto las piernas como el torso y los brazos. \n" +
                                "\tPaso 1: Siéntate en la máquina de remo y sujeta el manillar. \n" +
                                "\tPaso 2: Empuja con las piernas primero y luego tira del manillar hacia el pecho. \n" +
                                "\tPaso 3: Regresa a la posición inicial extendiendo los brazos y luego flexionando las piernas."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        508, "Russian twist", "Abdominales", 20, 3, 60, 5,
                        "Fortalece los oblicuos y mejora la rotación del torso. \n" +
                                "\tPaso 1: Siéntate en el suelo con las rodillas flexionadas y los pies elevados. \n" +
                                "\tPaso 2: Inclínate ligeramente hacia atrás y sujeta un peso con ambas manos. \n" +
                                "\tPaso 3: Gira el torso de un lado a otro, moviendo el peso de un lado al otro."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        509, "Escaladora", "Cardio", 15, 3, 60, 5,
                        "Imita el movimiento de subir escaleras, excelente para quemar calorías. \n" +
                                "\tPaso 1: Sube a la máquina y comienza a mover los pies como si subieras escalones. \n" +
                                "\tPaso 2: Mantén un ritmo constante, utilizando los manubrios para ayudarte si es necesario. \n" +
                                "\tPaso 3: Continúa durante el tiempo establecido."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        510, "Planck lateral", "Abdominales", 30, 3, 60, 5,
                        "Trabaja los oblicuos y mejora la estabilidad del core. \n" +
                                "\tPaso 1: Acuéstate de lado y levántate apoyándote en un antebrazo, manteniendo el cuerpo recto. \n" +
                                "\tPaso 2: Levanta la cadera del suelo y mantén una línea recta desde los pies hasta la cabeza. \n" +
                                "\tPaso 3: Sostén esta posición por el tiempo establecido, luego cambia de lado."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        511, "Bicicleta estática", "Cardio", 20, 5, 60, 5,
                        "Perfecta para sesiones de cardio de baja a alta intensidad. \n" +
                                "\tPaso 1: Ajusta el asiento a tu altura y siéntate. \n" +
                                "\tPaso 2: Comienza a pedalear a un ritmo constante ajustando la resistencia según sea necesario. \n" +
                                "\tPaso 3: Continúa pedaleando durante el tiempo establecido."
                ));

                rutinaCardioAbs.add(new Ejercicio(
                        512, "Abdominales con piernas elevadas", "Abdominales", 20, 3, 60, 5,
                        "Intensifica el trabajo en los abdominales inferiores. \n" +
                                "\tPaso 1: Recuéstate boca arriba y eleva las piernas rectas hacia el techo. \n" +
                                "\tPaso 2: Realiza un crunch elevando el torso hacia las piernas. \n" +
                                "\tPaso 3: Baja lentamente el torso manteniendo las piernas elevadas."
                ));

                rutinasPorGrupo.put(5, rutinaCardioAbs);
        }

        @Override
        public List<RutinasGimnasioRepository> buscarRutina() {
                return null;
        }

        public List<Ejercicio> obtenerEjerciciosAleatorios(int grupo) {
                List<Ejercicio> ejerciciosDelGrupo = rutinasPorGrupo.get(grupo);
                Collections.shuffle(ejerciciosDelGrupo);
                return ejerciciosDelGrupo.subList(0, 6);
        }


}
