(ns exEntrega1.exEntrega1)

(def notaAprovacao 60)

(defn classificarNota [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota notaAprovacao) "D"
    :else "F"))

(defn -main []
  (println "Quantos alunos na turma?")
  (let [totalAlunos (Integer/parseInt (read-line))] 

    (let [resultadoFinal
          (loop [alunoAtual 1
                 somaNotas 0
                 totalAprovados 0]
            (if (<= alunoAtual totalAlunos)
              (do
                (println (str "\nNome do aluno " alunoAtual ":"))
                (let [nome (read-line)] 
                  (println "Nota:")
                  (let [nota (Integer/parseInt (read-line)) 
                        conceito (classificarNota nota)]   

                    (println (str nome " - Conceito: " conceito)) 
                    (recur (inc alunoAtual)
                           (+ somaNotas nota)
                           (if (>= nota notaAprovacao) (inc totalAprovados) totalAprovados)))))

              {:soma somaNotas :aprovados totalAprovados}))]

      (let [somaFinal (:soma resultadoFinal)
            aprovadosFinal (:aprovados resultadoFinal)
            media (if (pos? totalAlunos) 
                    (/ (double somaFinal) totalAlunos)
                    0.0)]

        (println "\nEstatísticas da Turma: ")
        (println (str "Média da turma: " (format "%.1f" media)))
        (println (str "Aprovados: " aprovadosFinal))
        (println (str "Desempenho geral: " 
                      (if (>= media 80)
                        "Turma excelente!"
                        (if (>= media 60)
                          "Bom desempenho!"
                          "É necessário melhorar!"))))))))