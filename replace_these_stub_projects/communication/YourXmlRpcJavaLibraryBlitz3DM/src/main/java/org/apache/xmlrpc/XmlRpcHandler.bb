; jpackage org.apache.xmlrpc
; jinterface XmlRpcHandler
; jabstract XmlRpcHandler execute_2
Global XmlRpcHandler__sinit% = 0
Function XmlRpcHandler__clinit%()
    If (XmlRpcHandler__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcHandler__sinit = 1
    Return 0
    Return 0
End Function

