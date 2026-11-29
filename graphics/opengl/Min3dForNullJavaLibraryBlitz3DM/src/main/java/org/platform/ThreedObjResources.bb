; jpackage org.platform
; jclass ThreedObjResources extends Object
; jfield ThreedObjResources hashtable
Global ThreedObjResources__sinit% = 0
Global ThreedObjResources__sv_instance% = 0
Function ThreedObjResources__sget_instance%()
    ThreedObjResources__clinit()
    Return ThreedObjResources__sv_instance
    Return 0
End Function
Function ThreedObjResources__sset_instance%(v%)
    ThreedObjResources__clinit()
    ThreedObjResources__sv_instance = v
    Return v
    Return 0
End Function
Function ThreedObjResources__clinit%()
    If (ThreedObjResources__sinit <> 0) Then
        Return 0
    EndIf
    ThreedObjResources__sinit = 1
    Object__clinit()
    ThreedObjResources__sv_instance = ThreedObjResources__new_0()
    Return 0
    Return 0
End Function
Function ThreedObjResources__initFields%(this%)
    ThreedObjResources__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreedObjResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThreedObjResources__initFields(this)
    Return 0
End Function
Function ThreedObjResources__new_0%()
    Local this%
    ThreedObjResources__clinit()
    this = jnew(jcid_ThreedObjResources, jsize_ThreedObjResources)
    ThreedObjResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreedObjResources__s_getInstance_0%()
    ThreedObjResources__clinit()
    Return ThreedObjResources__sget_instance()
    Return 0
    Return 0
End Function
Function ThreedObjResources__m_get_1__pS%(this%, p_resourceName%)
    Local l_resourceName%, l_resourceName2%
    l_resourceName = p_resourceName
    l_resourceName2 = jm_get_1__hS(ThreedObjResources__uget_hashtable(this), l_resourceName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_resourceName2 <> 0) Then
        Return l_resourceName2
    EndIf
    Return l_resourceName
    Return 0
    Return 0
End Function

