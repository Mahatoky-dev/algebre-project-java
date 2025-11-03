# objectif :
- cree des relations qu'ons va pourvoir manipluler .

# action possible :
- union 
- intercetion
- soustraction
- op cartezienne

# todo list :
- [ok] creation des classe Utile 
    - [ok] Relation
        - [ok] String nom
        - [ok] String[] colonnes
        - [ok] Domaine[] domaines
        - [ok] Individu[] individus

    - [ok] Domaine
        - [ok] Class[] listeClass

    - [ok] Individu
        - [ok] Object[] atribut

- creation des methodes de chaque classe :
    - Domaine :
        - [ok] boolean contentClass(class type)
        - Union(Domaine)

    - Relation :
        - [ok] contructeur(nom,Domaine)
        - [ok] fontcion pour ajouté un individu
            - [ok] verifier si les types de chaque colomne de l'individu est dans le domaine de la column corespendente
        - [ok] afficher les atributs , et les individu d'une Relation
            - [ok] afficher le nom du tab
            - [ok] les atribut
            - [ok] les individu
            - [ok] le nb total d'individu

        - Relation union(Relation otherRelation)
            - atribut name
                - [ok] verifier si le nb d'atribut sont les meme
                - [ok] si les nb d'atribut sont les memes parcourire les 2 atribut des 2 relation :
                    - [ok] si les atribut sont les meme (meme nom) on va simplement donné le nom de l'atribut au nouvelle relation le meme nom d'atr 
                    - [ok] si non on va donné un nouveau non , x ou y

            - domaine 
                - Cree des fonction dans domaine :
                    - [ok] fonction comparTo : 
                        - [ok] si les classe dans le domaine sont les memes returné true
                    - fonction union :
                        - [ok] ajouté toute les classes du premier domaine dans la nouvelle 
                        - [ok] parcourir l'autre domaine , et si une classe n'est pas encore dans la premiere domaine ajouté dans la nouvelle domaine
                        - [ok] retourn une nouvelle domaine dons les elements sont ceux qui sont tous dans a ou b

                - [ok] Creation de la lsite des domaines pour la nouvelle relation     
                    - [ok] ajouté l'union l'union chaque domaine dans la nouvelle liste de domaine  
            - [ok] les individus :
                - [ok] Soit 2 ensemble A et B :
                    - [ok] si indiv apartient a A mais pas a B  ou indiv !apartient a A ap a B indiv va apartenire a A union B
                    - [ok] ajouté les individu dans la table a , et dans la table b 
        
        - [ok] Relation intercetion(Relation otherRelation)
            - [ok] les elments qui sont dans A et dans B
                - [ok] parcourire A 
                    - [ok] pour chaque element dans A verifier s'il est dans B , si oui , On l'ajouté
        -  [ok] Relation soustraction(Relation otherRelation)
            - [ok] seul les elemnts dans A qui ne sont pas dans b reste
        
        - Relation opCartezienne(Relation otherRelation)
            - fusionné les atr 
                - utiliser la propriété addAllD'arrayList
            - fusionné les domaines
                - utiliser la propriété addAllD'arrayList
            - combiner chaque individu
                - parcourir les individus
                - pour chaque individu :
                    - cree in individu foncion de lui et de l'autre individu
    
    - [ok] Individu :
        - [ok] boolean comparTo(obj)
            - [ok] si toute les elements en format string de l'individu sont les meme : true 
            - [ok] si non false


# Domaine :
    Donné :
        - classe Possible
        - taille
        - valeur possible 

    Traitement :
        -  fixé la taille si elle est defini (pour les char String double et int)
        -  permetre seulment les valeurs possble si elle sont definit

    Resulat :
        - Exeption si la taille est enfrait lors de l'ajout d'individu dans la relation
        - Exeption si le type entré dans l'individu n'est pas dons la liste des valeurs possible



# ECRITURE DE CODE 
- creation : 
    - relations utiles
    - domaines a mettre dans les relations
    - type que le domaines peut prendre

- ajout des :
    - types dans chaque domaines coresp
    - domaines dans chaque relation coresp

- creation des individus
