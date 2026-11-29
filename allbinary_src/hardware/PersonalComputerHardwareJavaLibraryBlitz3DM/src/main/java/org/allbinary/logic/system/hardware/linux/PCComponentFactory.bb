; jpackage org.allbinary.logic.system.hardware.linux
; jclass PCComponentFactory extends Object
; jfield PCComponentFactory logUtil componentFactory
Global PCComponentFactory__sinit% = 0
Global PCComponentFactory__sv_instance% = 0
Function PCComponentFactory__sget_instance%()
    PCComponentFactory__clinit()
    Return PCComponentFactory__sv_instance
    Return 0
End Function
Function PCComponentFactory__sset_instance%(v%)
    PCComponentFactory__clinit()
    PCComponentFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PCComponentFactory__clinit%()
    If (PCComponentFactory__sinit <> 0) Then
        Return 0
    EndIf
    PCComponentFactory__sinit = 1
    Object__clinit()
    PCComponentFactory__sv_instance = PCComponentFactory__new_0()
    Return 0
    Return 0
End Function
Function PCComponentFactory__initFields%(this%)
    PCComponentFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCComponentFactory__uset_componentFactory(this, ComponentFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCComponentFactory__s_getInstance_0%()
    PCComponentFactory__clinit()
    Return PCComponentFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PCComponentFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCComponentFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PCComponentFactory__new_0%()
    Local this%
    PCComponentFactory__clinit()
    this = jnew(jcid_PCComponentFactory, jsize_PCComponentFactory)
    PCComponentFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCComponentFactory__m_getInstance_2__pSS%(this%, p_component%, p_componentData%)
    Local l_component%, l_componentData%, jt_0%, l_e%, l_commonStrings%
    l_component = p_component
    l_componentData = p_componentData
    Repeat
        If (l_component <> 0) Then
            If (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_ETHERNET(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return Ethernet__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_BRIDGE(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return Bridge__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_IDE(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return HardDriveController__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_MULTIMEDIA(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return Media__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_SCSI(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return HardDriveController__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_USB(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return Usb__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_VGA(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return Video__new_1(l_componentData)
            ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_PCI(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
                Return PCI__new_1(l_componentData)
            EndIf
        EndIf
        Return Unknown__new_1(l_componentData)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PCComponentFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return Unknown__new_1(jgetf_EXCEPTION(l_commonStrings))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCComponentFactory__m_getComponentType_1__pS%(this%, p_component%)
    Local l_component%
    l_component = p_component
    If (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_ETHERNET(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_ETHERNET(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_BRIDGE(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_BRIDGE(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_IDE(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_IDE(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_MULTIMEDIA(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_MULTIMEDIA(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_SCSI(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_SCSI(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_USB(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_USB(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_indexOf_1__hS(l_component, jm_toString_0(jgetf_VGA(PCComponentFactory__uget_componentFactory(this)))) >= 0) Then
        Return jm_toString_0(jgetf_VGA(PCComponentFactory__uget_componentFactory(this)))
    ElseIf (jm_compareTo_1__hS(l_component, jm_toString_0(jgetf_PCI(PCComponentFactory__uget_componentFactory(this)))) = 0) Then
        Return jm_toString_0(jgetf_PCI(PCComponentFactory__uget_componentFactory(this)))
    EndIf
    Return jm_toString_0(jgetf_UNKNOWN(PCComponentFactory__uget_componentFactory(this)))
    Return 0
    Return 0
End Function

