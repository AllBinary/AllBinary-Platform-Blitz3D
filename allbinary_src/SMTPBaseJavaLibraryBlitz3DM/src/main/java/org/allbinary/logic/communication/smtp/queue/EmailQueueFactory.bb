; jpackage org.allbinary.logic.communication.smtp.queue
; jclass EmailQueueFactory extends Object
Global EmailQueueFactory__sinit% = 0
Global EmailQueueFactory__sv_emailQueueInterface% = 0
Function EmailQueueFactory__sget_emailQueueInterface%()
    EmailQueueFactory__clinit()
    Return EmailQueueFactory__sv_emailQueueInterface
    Return 0
End Function
Function EmailQueueFactory__sset_emailQueueInterface%(v%)
    EmailQueueFactory__clinit()
    EmailQueueFactory__sv_emailQueueInterface = v
    Return v
    Return 0
End Function
Function EmailQueueFactory__clinit%()
    If (EmailQueueFactory__sinit <> 0) Then
        Return 0
    EndIf
    EmailQueueFactory__sinit = 1
    Object__clinit()
    EmailQueueFactory__sv_emailQueueInterface = BasicEmailQueue__s_getInstance_0()
    Return 0
    Return 0
End Function
Function EmailQueueFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmailQueueFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailQueueFactory__initFields(this)
    Return 0
    Return 0
End Function
Function EmailQueueFactory__new_0%()
    Local this%
    EmailQueueFactory__clinit()
    this = jnew(jcid_EmailQueueFactory, jsize_EmailQueueFactory)
    EmailQueueFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailQueueFactory__s_getInstance_0%()
    EmailQueueFactory__clinit()
    Return EmailQueueFactory__sget_emailQueueInterface()
    Return 0
    Return 0
End Function

