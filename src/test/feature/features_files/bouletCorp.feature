Feature: vérifier l affichage des widgets sur la page A propos 
Entant que utlisateur je souhaite accéder à la page A propos de site BouletCorp 
à fin de vérifier les réseaux sociaux

@Apropos
Scenario: l'utilisateur verifier les widgets réseaux sociaux sur la page A propos
 Given j ouvre le lien de site BouletCorp
 When je clique sur le lien A propos
 Then la page A propos est bien affichée
 And le widget twitch est bien affiché
 And le widget mastodon est bien affiché
 And le widget instagram1 est bien affiché
 And le widget instagram2 est bien affiché
 And le widget artstation est bien affiché
 And le widget lesnouillesrampantes est bien affiché 

