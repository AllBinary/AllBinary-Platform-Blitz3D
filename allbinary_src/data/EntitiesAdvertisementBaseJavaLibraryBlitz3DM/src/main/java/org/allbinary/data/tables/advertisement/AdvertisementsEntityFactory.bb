; jpackage org.allbinary.data.tables.advertisement
; jclass AdvertisementsEntityFactory extends Object
Global AdvertisementsEntityFactory__sinit% = 0
Global AdvertisementsEntityFactory__sv_CLASSNAME% = 0
Function AdvertisementsEntityFactory__sget_CLASSNAME%()
    AdvertisementsEntityFactory__clinit()
    Return AdvertisementsEntityFactory__sv_CLASSNAME
    Return 0
End Function
Function AdvertisementsEntityFactory__sset_CLASSNAME%(v%)
    AdvertisementsEntityFactory__clinit()
    AdvertisementsEntityFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Function AdvertisementsEntityFactory__clinit%()
    If (AdvertisementsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementsEntityFactory__sinit = 1
    Object__clinit()
    AdvertisementsEntityFactory__sv_CLASSNAME = jr_str(jls_adcef3792a83261e)
    Return 0
    Return 0
End Function
Function AdvertisementsEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementsEntityFactory__new_0%()
    Local this%
    AdvertisementsEntityFactory__clinit()
    this = jnew(jcid_AdvertisementsEntityFactory, jsize_AdvertisementsEntityFactory)
    AdvertisementsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementsEntityFactory__s_getInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    AdvertisementsEntityFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return AdvertisementsEntity__new_0()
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
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_cf805b9687496b87), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_adcef3792a83261e "org.allbinary.data.tables.AdvertisementEntity"
; jstr jls_cf805b9687496b87 "AdvertisementEntityFactory"

