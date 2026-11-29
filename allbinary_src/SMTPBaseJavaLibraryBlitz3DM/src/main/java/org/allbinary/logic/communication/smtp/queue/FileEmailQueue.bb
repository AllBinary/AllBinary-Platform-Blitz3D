; jpackage org.allbinary.logic.communication.smtp.queue
; jclass FileEmailQueue extends Object
; jfield FileEmailQueue domDocumentQueueInterface
Global FileEmailQueue__sinit% = 0
Function FileEmailQueue__clinit%()
    If (FileEmailQueue__sinit <> 0) Then
        Return 0
    EndIf
    FileEmailQueue__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FileEmailQueue__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileEmailQueue__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileEmailQueue__initFields(this)
    Return 0
    Return 0
End Function
Function FileEmailQueue__new_0%()
    Local this%
    FileEmailQueue__clinit()
    this = jnew(jcid_FileEmailQueue, jsize_FileEmailQueue)
    FileEmailQueue__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

