    package com.mycompany.sistemarestaurante.model;

    public class DetallePedido {
        //Atributos
        private int id;
        private Pedido pedido;
        private Plato plato;
        private int cantidad;
        private double subtotal;

        //Constructor vacio
        public DetallePedido(){
            this.subtotal = 0.00;
        }

        //Método constructor
        public DetallePedido(int id, Pedido pedido, Plato plato, int cantidad) {
            this.id = id;
            this.pedido = pedido;
            this.plato = plato;
            this.cantidad = cantidad;
            this.subtotal = 0.00;
        }

        public DetallePedido(Plato plato, int cantidad) {
            this.plato = plato;
            this.cantidad = cantidad;
            this.subtotal = 0.00;
        }



        public int getId() {
            return id;
        }

        //Getters
        public Pedido getPedido() {
            return pedido;
        }

        public void setId(int id) {
            this.id = id;
        }

        public void setPedido(Pedido pedido) {
            this.pedido = pedido;
        }

        public void setPlato(Plato plato) {
            this.plato = plato;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        //Setters
        public void setSubtotal(double subtotal) {    
            this.subtotal = subtotal;
        }

        public double getSubtotal() {
            return subtotal;
        }

        public Plato getPlato(){
            return plato;
        }

        public int getCantidad(){
            return cantidad;
        }

        //Método calcularSubtotal
        public double calcularSubtotal() {
            double sub = plato.getPrecio() * cantidad;
            this.subtotal = sub;
            return sub;
        }        
    }
