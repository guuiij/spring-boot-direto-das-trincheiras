🧪 Exercício 1 – Criar DTOs e Mapper
Objetivo: praticar a separação entre domínio e DTOs.

Cenário:
Você tem a entidade Studio com os campos: id, name, foundedYear.

Tarefa:
Crie StudioPostRequest com o campo name.

Crie StudioPostResponse com os campos id, name, foundedYear.

Crie StudioGetResponse com os mesmos campos do response.

Crie o StudioMapper com os métodos:

Studio toStudio(StudioPostRequest request)

StudioPostResponse toStudioPostResponse(Studio studio)

StudioGetResponse toStudioGetResponse(Studio studio)

List<StudioGetResponse> toStudioGetResponseList(List<Studio> studios)

🧪 Exercício 2 – Atualizar Controller com DTOs
Objetivo: aplicar os DTOs e o mapper no controller.

Tarefa:
Crie o endpoint @PostMapping que recebe StudioPostRequest e retorna StudioPostResponse.

Crie o endpoint @GetMapping que retorna List<StudioGetResponse>.

Crie o endpoint @GetMapping("{id}") que retorna StudioGetResponse.

🧪 Exercício 3 – Refatorar código manual para MapStruct
Objetivo: entender o ganho do MapStruct.

Tarefa:
Escreva o código de conversão manual entre DTO e entidade.

Substitua esse código pelo uso do StudioMapper.

Compare os dois e anote o que ficou mais limpo e fácil de manter.

🧪 Exercício 4 – Criar um novo recurso com base no que aprendeu
Objetivo: aplicar tudo sozinho.

Tarefa:
Crie uma nova entidade chamada Character com os campos id, name, animeName.

Crie os DTOs de request e response.

Crie o mapper.

Crie os endpoints de POST e GET usando os DTOs e o mapper.