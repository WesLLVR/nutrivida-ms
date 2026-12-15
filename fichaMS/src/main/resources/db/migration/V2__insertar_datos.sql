INSERT INTO ficha (paciente_id, nutricionista_id, fecha, peso, talla, cintura, imc, observaciones, plan_alimenticio) VALUES
    (2, 1, CURRENT_DATE - INTERVAL '30' DAY, 92, 1.78, 101, 29,
     'Primera evaluación. Se acuerda meta de bajar 4 kg en dos meses.',
     'Desayuno: avena con fruta. Almuerzo: media porción de proteína, ensalada y legumbres. Once: yogur natural. Cena liviana.'),
    (2, 1, CURRENT_DATE - INTERVAL '15' DAY, 90.4, 1.78, 99, 28.5,
     'Buena adherencia al plan. Se aumenta la actividad física a 3 veces por semana.',
     'Se mantiene el plan anterior y se agregan dos colaciones con fruta o frutos secos.');
