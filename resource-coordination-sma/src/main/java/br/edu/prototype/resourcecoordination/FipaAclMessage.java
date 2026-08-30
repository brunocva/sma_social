package br.edu.prototype.resourcecoordination;

/** Minimal in-process FIPA-ACL envelope used for explicit agent communication. */
public final class FipaAclMessage<T> {
    public enum Performative { INFORM, REQUEST, PROPOSE }
    private final Performative performative; private final String sender; private final String receiver; private final T content;
    public FipaAclMessage(Performative p, String sender, String receiver, T content) { this.performative=p; this.sender=sender; this.receiver=receiver; this.content=content; }
    public Performative getPerformative(){return performative;} public String getSender(){return sender;} public String getReceiver(){return receiver;} public T getContent(){return content;}
}
