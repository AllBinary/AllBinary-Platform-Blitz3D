; jpackage org.allbinary.game.part
; jclass PartInterfaceUtil extends Object
Global PartInterfaceUtil__sinit% = 0
Global PartInterfaceUtil__sv_SINGLETON% = 0
Function PartInterfaceUtil__sget_SINGLETON%()
    PartInterfaceUtil__clinit()
    Return PartInterfaceUtil__sv_SINGLETON
    Return 0
End Function
Function PartInterfaceUtil__sset_SINGLETON%(v%)
    PartInterfaceUtil__clinit()
    PartInterfaceUtil__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PartInterfaceUtil__clinit%()
    If (PartInterfaceUtil__sinit <> 0) Then
        Return 0
    EndIf
    PartInterfaceUtil__sinit = 1
    Object__clinit()
    PartInterfaceUtil__sv_SINGLETON = jr_newArray(0)
    Return 0
    Return 0
End Function
Function PartInterfaceUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PartInterfaceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PartInterfaceUtil__initFields(this)
    Return 0
End Function
Function PartInterfaceUtil__new_0%()
    Local this%
    PartInterfaceUtil__clinit()
    this = jnew(jcid_PartInterfaceUtil, jsize_PartInterfaceUtil)
    PartInterfaceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PartInterfaceUtil__s_getZeroArray_0%()
    PartInterfaceUtil__clinit()
    Return PartInterfaceUtil__sget_SINGLETON()
    Return 0
    Return 0
End Function

