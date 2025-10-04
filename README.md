# Algoritmo RSA
L'RSA si basa sulla difficoltà nel fattorizzare un numero intero N molto grande ottenuto dal prodotto di due numeri primi (p e q, anch'essi molto grandi) che restano segreti. 

#### Passi dell'algoritmo con un esempio:
- Alice vuole trasmettere un messaggio m a Roberto: affinché il dialogo resti confidenziale sarà Roberto a dover creare la coppia di chiavi K(pub) e K(priv) rispettivamente pubblica e privata.
- Roberto crea la chiave pubblica costituita da una coppia di numeri K(pub) = (N, N(pub)) e la chiave privata costituita da una coppia di numeri K(priv) = (N, N(priv)). 
- Per prima cosa sceglie due numeri primi p e q e li moltiplica tra loro ottenendo N = p * q 
- V = (p - 1) * (q - 1) e sceglie N(priv) in modo tale che non abbia fattori in comune con V.
- Ricava N(pub) dall'equazione: (N(pub) * N(priv)) #mod V = 1

### Esempio
- scelgo p = 3 e q = 11 come numeri primi, da cui N = 33; 
- calcolo V= (3 - 1) - (11 - 1) = 20; 
- scelgo N(priv) = 7 che non fattori in tomune con V = 20;
- tra le possibili soluzioni dell'equazione (N(pub) * 7) mod 20 = 1 scelgo N(pub) = 3 visto che (3 * 7) mod 20 = 21 mod 20= 1; 
- avrò le chiavi K(priv) = (3,7) e K(pub) = (33,3). 

Roberto distribuisce la chiave pubblica ad Alice e sta molto attento a non divulgare N(priv)

Alice può cifrare e poi trasmettere m usando la chiave pubblica ricevuta. L'algoritmo RSA per cifrare utilizza la funzione:

#### c = m^(N(pub) mod N)