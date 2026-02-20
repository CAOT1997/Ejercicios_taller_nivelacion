
# Git.md

### Preguntas del taller (1 - 14) 

#### ***1 ¿Qué es un repositorio en Git y cómo se diferencia de un proyecto “normal”?***

###### - Un repositorio en Git es una carpeta virtual que almacena un proyecto junto con todo su historial de cambios. La diferencia entre un repositorio en Git y un proyecto normal, es que, el repositorio en Git permite controlar las versiones, volver a estados anteriores, trabajar en equipo simultáneamente sin sobrescribir en los cambios y registrar quien realiza cada cambio; mientras que, en un proyecto normal solo se conserva la versión actual de los cambios y el trabajo es realizado individualmente.

#### ***2 ¿Cuáles son las tres áreas principales de Git (working directory, staging area/index y repository) y qué papel cumple cada una?***

Las tres áreas principales de Git son: el directorio de trabajo, el área de preparación y el repositorio.
- ***Directorio de trabajo (working directory):*** En esta área se editan los archivos del proyecto.
- ***Área de preparación (staging area/index):*** Esta área es el lugar temporal donde se seleccionan que cambios irán al próximo commit. El git add es el comando que se utiliza para preparar dichos cambios.
- ***Repositorio (repository):*** En esta área se almacenan permanentemente los commits del proyecto. 

#### ***3 ¿Cómo representa Git los cambios internamente? (objetos blob, tree, commit y tag).***
Git representa los cambios internamente mediante una estructura de objetos, tales como: blob, tree, commit y tag.
- ***Blob:*** Guarda el contenido de un archivo.
- ***Tree:*** Guarda la estructura de las carpetas y los archivos; además, funciona como un directorio.
- ***Commit:*** Guarda los snapshots del proyecto con autor, fecha, mensaje, referencia al commit anterior y referencia al tree principal.
- ***Tag (etiqueta):*** Referencia con nombre a un commit específico; además, se usa para marcar las versiones más importantes del proyecto.

#### ***4 ¿Cómo se crea un commit y qué información almacena un objeto commit?***
Un commit se crea en dos pasos principales:
- ***Agregar los cambios al área de preparación.***
Si se quiere guardar un archivo se utiliza el comando git add nombreArchivo y si se quiere agregar todos los cambios se utiliza el comando git add .
- ***Se crea el commit con un mensaje descriptivo, para ello, se utiliza el comando git commit -m “mensaje que describa el cambio”.***
Un objeto commit almacena: estado del proyecto, autor, fecha y hora, mensaje descriptivo y referencia al commit anterior.

#### ***5 ¿Cuál es la diferencia entre git pull y git fetch?***
###### La  diferencia entre git pull y git fetch es que, git fetch descarga los cambios del repositorio remoto pero no los mezcla con la rama del proyecto, solo actualiza la información del repositorio remoto; mientras que, git pull descarga los cambios del repositorio remoto y los mezcla con la rama del proyecto.

#### ***6 ¿Qué es un branch (rama) en Git y cómo Git gestiona los punteros a commits?***
###### En git un branch (rama) es una línea de desarrollo independiente. Git utiliza punteros para señalar el último commit de cada rama. Estos, sirven para trabajar en nuevas funciones sin afectar la rama principal.

#### ***7 ¿Cómo se realiza un merge y qué conflictos pueden surgir? ¿Cómo se resuelven?***
###### Un merge se realiza al combinar los cambios de dos ramas. Los conflictos surgen cuando dos personas modifican la misma línea, cuando una persona elimina un archivo que otra modificó y cuando hay cambios en la misma parte del archivo.
Para resolver los conflictos en git se necesita:
- *Identificar el conflicto.*
- *Abrir el archivo en conflicto.*
- *Editar manualmente el archivo.*
- *Guardar el archivo corregido.*
- *Marcar el conflicto como resuelto.*
- *Finalizar el merge.*

#### ***8 ¿Cómo funciona el área de staging (git add) y qué pasa si omito este paso?***
###### El staging (git add) permite seleccionar exactamente que cambios van al siguiente commit. Si se omite este paso, git no incluye en el commit los cambios que se realizaron.

#### ***9 ¿Qué es el archivo .gitignore y cómo influye en el seguimiento de archivos?***
###### Un archivo .gitignore es un archivo especial que le dice a git que archivos y/o carpetas no se deben subir al repositorio; es decir, los archivos y/o carpetas existen en el proyecto pero son ignorados por git. El .gitignore influye más que todo en el seguimiento de los archivos que no son controlados por git; esto hace que git no lo muestre en el git status y no pueda ser agregado con git add . 

#### ***10 ¿Cuál es la diferencia entre un “commit amend” (--amend) y un nuevo commit?***
###### La diferencia es que, el commit --amend  modifica el último commit (mensaje o archivos); mientras que, un nuevo commit agrega uno adicional al historial del proyecto.

#### ***11 ¿Cómo se utiliza git stash y en qué escenarios es útil?***
###### El comando git stash se utiliza para guardar de forma temporal los cambios que aún no se han confirmado (commit), esto permite limpiar el área de trabajo sin perder dichos cambios; en pocas palabras, pone los cambios en pausa. Además, este comando permite: ver, recuperar y eliminar los cambios guardados.
###### Es útil cuando se necesita cambiar de rama, hacer pull o pausar el trabajo sin hacer el commit.

#### ***12 ¿Qué mecanismos ofrece Git para deshacer cambios (por ejemplo, git reset, git revert, git checkout)?***
Los mecanismos que ofrece git para deshacer los cambios son:
- ***Git restore archivo:*** Se usa para descartar los cambios no guardados.
- ***Git reset:*** Se usa para quitar archivos del staging.
- ***Git revert:*** Se usa para crear un commit, anulando los cambios del commit anterior.
- ***Git checkout:*** Se usa para cambiar de estado; es decir, para volver a las versiones antiguas.

#### ***13 ¿Cómo funciona la configuración de remotos (origin, upstream) y qué comandos uso para gestión de forks?***
###### La configuración de remotos en Git funciona por medio de la asociación de nombres (como origin o upstream) a URLs de repositorios remotos. Esto permite que Git sepa desde dónde descargar cambios y a dónde enviar commits mediante los comandos fetch, pull y push.
###### Para gestionar forks se usan los siguientes comandos: git remote -v, git push origin main y git pull origin main.

#### ***14 ¿Cómo puedo inspeccionar el historial de commits (por ejemplo, git log, git diff, git show)?***
El historial de commits se puede inspeccionar por medio de los siguientes comandos:
- ***Git log:*** Se usa para ver el historial completo.
- ***Git log --oneline:*** Se usa para ver una versión más resumida.
- ***Git show:*** Se usa para ver los detalles de un commit específico.
- ***Git diff:*** Se usa para ver las diferencias entre cambios.

