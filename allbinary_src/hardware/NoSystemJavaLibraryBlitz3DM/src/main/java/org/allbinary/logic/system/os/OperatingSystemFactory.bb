; jpackage org.allbinary.logic.system.os
; jclass OperatingSystemFactory extends Object
; jfield OperatingSystemFactory logUtil genericOperatingSystem
Global OperatingSystemFactory__sinit% = 0
Global OperatingSystemFactory__sv_instance% = 0
Function OperatingSystemFactory__sget_instance%()
    OperatingSystemFactory__clinit()
    Return OperatingSystemFactory__sv_instance
    Return 0
End Function
Function OperatingSystemFactory__sset_instance%(v%)
    OperatingSystemFactory__clinit()
    OperatingSystemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OperatingSystemFactory__clinit%()
    If (OperatingSystemFactory__sinit <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__sinit = 1
    Object__clinit()
    OperatingSystemFactory__sv_instance = OperatingSystemFactory__new_0()
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__initFields%(this%)
    OperatingSystemFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__uset_genericOperatingSystem(this, NoOperatingSystem__sget_NO_OPERATING_SYSTEM())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__s_getInstance_0%()
    OperatingSystemFactory__clinit()
    Return OperatingSystemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__new_0%()
    Local this%
    OperatingSystemFactory__clinit()
    this = jnew(jcid_OperatingSystemFactory, jsize_OperatingSystemFactory)
    OperatingSystemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OperatingSystemFactory__m_getOperatingSystemInstance_0%(this%)
    Local l_commonStrings%, l_osString%, jt_0%, l_e%
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_osString = jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_d87190c27ee96681)), jm_toString_0(OperatingSystemFactory__uget_genericOperatingSystem(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(l_osString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), l_osString, this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(OperatingSystemFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OperatingSystemFactory__uget_genericOperatingSystem(this)
    Return 0
    Return 0
End Function
; jstr jls_d87190c27ee96681 "OperatingSystem Info: "

