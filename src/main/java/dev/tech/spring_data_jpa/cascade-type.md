# Cascade Type

São operações que serão desencadeadas no alvo da associação. 
Por exemplo, se o item tem um relacionamento 1:1 com QrCode, ao realizar
algum operação com Item, essa mesma operação pode também ser desencadeada
com QrCode.

### Persist

- Quando a entidade está sendo salva pela primeira vez, é chamado de
**persist** essa operação.

Esse tipo de cascade faz com que, ao salvar uma entidade pela primeira vez,
ela salva as entidades associadas (relacionamento) primeiro no banco caso não tenha sido criadas anteriormente
e depois cria a entidade associadora.

Isso evita a necessidade de ficar salvando uma entidade associada para associar ela
com o associador. Veja Tutorial06Test.

### Merge

Faz com que ao salvar as alterações da entidade associadora, também salve
as alterações das entidades filhas (associadas).

### Remove

Quando a entidade pai (associador) é removida do banco de dados, todas as entidades
filhas (associadas) são removidas do banco também.