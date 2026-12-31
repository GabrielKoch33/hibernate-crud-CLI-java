#!/usr/bin/env python3
"""Gera o seed.sql de tb_musculo e tb_exercicios.

Uso: python3 gerar_seed.py [exercises.json] [pt-BR.json] [--so-traduzidos]
"""
import json
import sys

# A região não existe nos JSONs: ajuste aqui se quiser outra classificação.
REGIOES = {
    "Superior": ["Back", "Biceps", "Chest", "Forearms", "Neck",
                 "Shoulders", "Trapezius", "Triceps"],
    "Core": ["Core", "Lower Back"],
    "Inferior": ["Adductors", "Calves", "Glutes", "Hamstrings",
                 "Quadriceps", "Tibialis"],
}


def sql(texto):
    """Literal SQL com aspas simples escapadas."""
    return "'" + texto.strip().replace("'", "''") + "'"


def carregar(caminho):
    with open(caminho, encoding="utf-8") as arquivo:
        return json.load(arquivo)


def main():
    args = [a for a in sys.argv[1:] if not a.startswith("--")]
    so_traduzidos = "--so-traduzidos" in sys.argv
    exercicios = carregar(args[0] if args else "exercises.json")
    traducao = carregar(args[1] if len(args) > 1 else "pt-BR.json")

    musculos = traducao["muscles"]
    regiao_de = {m: regiao for regiao, lista in REGIOES.items() for m in lista}

    linhas = ["BEGIN;", "", "-- Músculos"]
    for ingles, nome in sorted(musculos.items(), key=lambda item: item[1]):
        linhas.append(
            "INSERT INTO tb_musculo (mus_nome_musculo_principal, mus_regiao) "
            f"VALUES ({sql(nome)}, {sql(regiao_de[ingles])}) "
            "ON CONFLICT (mus_nome_musculo_principal) DO NOTHING;"
        )

    linhas += ["", "-- Exercícios"]
    vistos = set()
    sem_traducao = repetidos = 0
    for ex in exercicios:
        traduzido = traducao["exercises"].get(ex["slug"])
        if traduzido is None:
            sem_traducao += 1
            if so_traduzidos:
                continue
        nome = (traduzido or ex)["name"].strip()
        if nome.lower() in vistos:
            repetidos += 1
            continue
        vistos.add(nome.lower())

        # O schema aceita um músculo por exercício: usa o primeiro primário.
        principal = musculos[ex["primaryMuscles"][0]]
        linhas.append(
            "INSERT INTO tb_exercicios (exc_nome, mus_codigo) "
            f"VALUES ({sql(nome)}, (SELECT mus_codigo FROM tb_musculo "
            f"WHERE mus_nome_musculo_principal = {sql(principal)})) "
            "ON CONFLICT (exc_nome) DO NOTHING;"
        )
    linhas += ["", "COMMIT;", ""]

    with open("seed.sql", "w", encoding="utf-8") as saida:
        saida.write("\n".join(linhas))

    print(f"Músculos: {len(musculos)} | Exercícios: {len(vistos)} | "
          f"Sem tradução: {sem_traducao} | Nomes repetidos: {repetidos}")


if __name__ == "__main__":
    main()
