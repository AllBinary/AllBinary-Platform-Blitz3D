; jpackage org.allbinary.content
; jclass NotificationUtil extends Object
Global NotificationUtil__sinit% = 0
Global NotificationUtil__sv_SINGLETON% = 0
Function NotificationUtil__sget_SINGLETON%()
    NotificationUtil__clinit()
    Return NotificationUtil__sv_SINGLETON
    Return 0
End Function
Function NotificationUtil__sset_SINGLETON%(v%)
    NotificationUtil__clinit()
    NotificationUtil__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NotificationUtil__clinit%()
    If (NotificationUtil__sinit <> 0) Then
        Return 0
    EndIf
    NotificationUtil__sinit = 1
    Object__clinit()
    NotificationUtil__sv_SINGLETON = NotificationUtil__new_0()
    Return 0
    Return 0
End Function
Function NotificationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function NotificationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NotificationUtil__initFields(this)
    Return 0
End Function
Function NotificationUtil__new_0%()
    Local this%
    NotificationUtil__clinit()
    this = jnew(jcid_NotificationUtil, jsize_NotificationUtil)
    NotificationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NotificationUtil__s_getInstance_0%()
    NotificationUtil__clinit()
    Return NotificationUtil__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NotificationUtil__m_notify_3__pOSS%(this%, p_command%, p_resource%, p_message%)
    Local l_command%, l_resource%, l_message%
    l_command = p_command
    l_resource = p_resource
    l_message = p_message
    Return 0
    Return 0
End Function

