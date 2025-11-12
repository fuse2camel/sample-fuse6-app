package mx.redhat.fuse.demo.dataformat;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@XmlRootElement(name = "SourceMessage")
@XmlType(propOrder = { "source", "message" })
@XmlAccessorType(XmlAccessType.FIELD)
@ApiModel(description = "Simple source/message payload.", value = "SourceMessage")
@JsonIgnoreProperties(ignoreUnknown = true)
public class SourceMessage implements Serializable
{
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "source", required = true)
    @ApiModelProperty(
        name = "source",
        value = "The source of this message (e.g. system, user, external service).",
        dataType = "string",
        required = true
    )
    @JsonProperty("source")
    private String source;

    @XmlElement(name = "message", required = false)
    @ApiModelProperty(
        name = "message",
        value = "The message content.",
        dataType = "string",
        required = false
    )
    @JsonProperty("message")
    private String message;

    /**
     * Default constructor, source and message will be null.
     */
    public SourceMessage()
    {
        this(null, null);
    }

    public SourceMessage(String source, String message)
    {
        super();
        setSource(source);
        setMessage(message);
    }

    public String getSource()
    {
        return source;
    }

    public void setSource(String source)
    {
        this.source = source;
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

}






