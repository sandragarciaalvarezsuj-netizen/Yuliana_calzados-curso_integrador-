import matplotlib; matplotlib.use("Agg")
import matplotlib.pyplot as plt
acts=[("Introducción, Índice, Justificación, Objetivos",0,1),
("Aspectos de la organización (Visión, Misión, Descripción de la empresa)",0,1),
("Ámbito del Proyecto (Área, RR.HH., Software, Hardware)",0,1),
("Cronograma de Actividades",0,1),
("Recopilación de requerimientos (entrevista, cuestionario, observación)",0,2),
("Modelado del Proceso de Negocio (BPMN)",1,3),
("Modelo de Análisis del Negocio (actores, CU negocio, trabajadores, entidades, realizaciones)",2,4),
("Matriz de requerimientos funcionales y no funcionales",3,5),
("Casos de Uso del sistema",4,6),
("Especificación de los casos de uso",5,7),
("Paquete de análisis",6,7),("Clases de entidad",6,7),
("Realizaciones de caso de uso",6,8),("Diagrama de comunicación",7,8),
("Diagrama de secuencia",7,9),("Modelo conceptual / Diagrama de clases",8,9),
("Modelo lógico",8,9),("Modelo físico",8,10),("Tarjeta CRC de cada clase",9,10),
("Patrón de diseño",9,11),("Diagrama de estructura compuesta",10,12),
("Diagrama de tiempo",11,13),("Diagrama de despliegue",12,14),
("Diagrama de componentes",13,15),("Capturas de pantalla del software",14,16),
("Descripción de la implementación al usuario final",15,17),
("Pruebas (tipos) y formatos de validación",16,18)]
def col(s):
    return "#C9A46A" if s<4 else "#B08A55" if s<9 else "#8C6A3F" if s<14 else "#5C4427"
fig,ax=plt.subplots(figsize=(13.653,10.24),dpi=150)
n=len(acts)
for i,(name,a,b) in enumerate(acts):
    y=n-1-i
    ax.barh(y,b-a,left=a,height=0.62,color=col(a),edgecolor="#5a4630",linewidth=0.8,zorder=3)
ax.set_yticks(range(n)); ax.set_yticklabels([a[0] for a in acts][::-1],fontsize=8.5)
ax.set_xticks(range(1,19)); ax.set_xlim(0,18); ax.set_ylim(-0.6,n-0.4)
ax.tick_params(axis="x",labelsize=9)
for x in range(1,19): ax.axvline(x,color="#e3dcc4",lw=0.8,zorder=1)
for x,l in [(5,"APF1"),(10,"APF2"),(15,"APF3"),(18,"Entrega final")]:
    ax.axvline(x,color="#9b2c2c",ls="--",lw=1.6,zorder=4)
    ax.text(x,n-0.25,l,ha="center",va="bottom",color="#8b1e1e",fontsize=9,fontweight="bold")
for s in ("top","right"): ax.spines[s].set_visible(False)
ax.set_title("Diagrama de Gantt — Proyecto Calzados Yuliana",fontsize=15,fontweight="bold",color="#3b2f1e",pad=24)
plt.tight_layout()
plt.savefig("/tmp/gantt/gantt.png",facecolor="white")
