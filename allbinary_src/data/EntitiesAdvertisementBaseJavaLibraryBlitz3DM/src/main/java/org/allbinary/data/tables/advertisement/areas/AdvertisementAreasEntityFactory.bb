; jpackage org.allbinary.data.tables.advertisement.areas
; jclass AdvertisementAreasEntityFactory extends Object
Global AdvertisementAreasEntityFactory__sinit% = 0
Global AdvertisementAreasEntityFactory__sv_CLASSNAME% = 0
Function AdvertisementAreasEntityFactory__sget_CLASSNAME%()
    AdvertisementAreasEntityFactory__clinit()
    Return AdvertisementAreasEntityFactory__sv_CLASSNAME
    Return 0
End Function
Function AdvertisementAreasEntityFactory__sset_CLASSNAME%(v%)
    AdvertisementAreasEntityFactory__clinit()
    AdvertisementAreasEntityFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Function AdvertisementAreasEntityFactory__clinit%()
    If (AdvertisementAreasEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementAreasEntityFactory__sinit = 1
    Object__clinit()
    AdvertisementAreasEntityFactory__sv_CLASSNAME = jr_str(jls_adcef3792a83261e)
    Return 0
    Return 0
End Function
Function AdvertisementAreasEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementAreasEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreasEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementAreasEntityFactory__new_0%()
    Local this%
    AdvertisementAreasEntityFactory__clinit()
    this = jnew(jcid_AdvertisementAreasEntityFactory, jsize_AdvertisementAreasEntityFactory)
    AdvertisementAreasEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementAreasEntityFactory__s_getInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    AdvertisementAreasEntityFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return AdvertisementAreasEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_83ec5869b1824a4d), jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_83ec5869b1824a4d "AdvertisementAreasEntityFactory"
; jstr jls_adcef3792a83261e "org.allbinary.data.tables.AdvertisementEntity"

