; jpackage org.apache.xmlrpc
; jclass XmlRpcException extends Exception
Global XmlRpcException__sinit% = 0
Function XmlRpcException__clinit%()
    If (XmlRpcException__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function XmlRpcException__initFields%(this%)
    Return 0
    Return 0
End Function
Function XmlRpcException__init_2%(this%, p_code%, p_message%)
    Local l_code%, l_message%
    l_code = p_code
    l_message = p_message
    Exception__init_1(this, l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcException__initFields(this)
    Return 0
    Return 0
End Function
Function XmlRpcException__new_2%(p_code%, p_message%)
    Local this%
    XmlRpcException__clinit()
    this = jnew(jcid_XmlRpcException, jsize_XmlRpcException)
    XmlRpcException__init_2(this, p_code, p_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

