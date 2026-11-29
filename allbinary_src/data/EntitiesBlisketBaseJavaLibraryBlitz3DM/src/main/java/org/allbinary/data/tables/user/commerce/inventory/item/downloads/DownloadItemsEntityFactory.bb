; jpackage org.allbinary.data.tables.user.commerce.inventory.item.downloads
; jclass DownloadItemsEntityFactory extends Object
; jfield DownloadItemsEntityFactory logUtil
Global DownloadItemsEntityFactory__sinit% = 0
Global DownloadItemsEntityFactory__sv_instance% = 0
Function DownloadItemsEntityFactory__sget_instance%()
    DownloadItemsEntityFactory__clinit()
    Return DownloadItemsEntityFactory__sv_instance
    Return 0
End Function
Function DownloadItemsEntityFactory__sset_instance%(v%)
    DownloadItemsEntityFactory__clinit()
    DownloadItemsEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function DownloadItemsEntityFactory__clinit%()
    If (DownloadItemsEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemsEntityFactory__sinit = 1
    Object__clinit()
    DownloadItemsEntityFactory__sv_instance = DownloadItemsEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function DownloadItemsEntityFactory__initFields%(this%)
    DownloadItemsEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsEntityFactory__s_getInstance_0%()
    DownloadItemsEntityFactory__clinit()
    Return DownloadItemsEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function DownloadItemsEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function DownloadItemsEntityFactory__new_0%()
    Local this%
    DownloadItemsEntityFactory__clinit()
    this = jnew(jcid_DownloadItemsEntityFactory, jsize_DownloadItemsEntityFactory)
    DownloadItemsEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemsEntityFactory__m_getDownloadItemsEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return DownloadItemsEntity__new_0()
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DownloadItemsEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

