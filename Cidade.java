package ModificadoresAcesso;

class Cidade  {
	private String nomeCidade;
	private Estado estado;
	
	protected String getNomeCidade() {
		return nomeCidade;
	}
	protected void setNomeCidade(String nomeCidade) {
		this.nomeCidade = nomeCidade;
	}
	protected Estado getEstado() {
		return estado;
	}
	protected void setEstado(Estado estado) {
		this.estado = estado;
	}
	
	
}