; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellPositionFactory extends GeographicMapCellPositionBaseFactory
; jfield GeographicMapCellPositionFactory logUtil
Global GeographicMapCellPositionFactory__sinit% = 0
Global GeographicMapCellPositionFactory__sv_hashtable% = 0
Function GeographicMapCellPositionFactory__sget_hashtable%()
    GeographicMapCellPositionFactory__clinit()
    Return GeographicMapCellPositionFactory__sv_hashtable
    Return 0
End Function
Function GeographicMapCellPositionFactory__sset_hashtable%(v%)
    GeographicMapCellPositionFactory__clinit()
    GeographicMapCellPositionFactory__sv_hashtable = v
    Return v
    Return 0
End Function
Function GeographicMapCellPositionFactory__clinit%()
    If (GeographicMapCellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionFactory__sinit = 1
    GeographicMapCellPositionBaseFactory__clinit()
    GeographicMapCellPositionFactory__sv_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionFactory__initFields%(this%)
    GeographicMapCellPositionFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionFactory__init_0%(this%)
    GeographicMapCellPositionBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeographicMapCellPositionFactory__initFields(this)
    Return 0
End Function
Function GeographicMapCellPositionFactory__new_0%()
    Local this%
    GeographicMapCellPositionFactory__clinit()
    this = jnew(jcid_GeographicMapCellPositionFactory, jsize_GeographicMapCellPositionFactory)
    GeographicMapCellPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionFactory__m_getInstance_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%, l_commonStrings%, l_allBinaryTiledLayer%, l_geographicMapCellPositionFactoryCanBeNull%
    l_geographicMapInterface = p_geographicMapInterface
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionFactoryCanBeNull = jm_get_1__hU(GeographicMapCellPositionFactory__sget_hashtable(), jm_getDataId_0(l_allBinaryTiledLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPositionFactoryCanBeNull = 0) Then
        jm_putF_3__hSOS(GeographicMapCellPositionFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_ce435ebef00f3a59)), jm_intValue_0(jm_getDataId_0(l_allBinaryTiledLayer)))), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCellPositionFactoryCanBeNull = BasicGeographicMapCellPositionFactory__new_1(l_geographicMapInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hUO(GeographicMapCellPositionFactory__sget_hashtable(), jm_getDataId_0(l_allBinaryTiledLayer), l_geographicMapCellPositionFactoryCanBeNull)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_geographicMapCellPositionFactoryCanBeNull
    Else
        jm_putF_3__hSOS(GeographicMapCellPositionFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_29a16fcf68f9de43)), jm_intValue_0(jm_getDataId_0(l_allBinaryTiledLayer)))), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_geographicMapCellPositionFactoryCanBeNull
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionFactory__s_getHashtable_0%()
    GeographicMapCellPositionFactory__clinit()
    Return GeographicMapCellPositionFactory__sget_hashtable()
    Return 0
    Return 0
End Function
; jstr jls_29a16fcf68f9de43 "Reusing GeographicMapCellPositionFactory for TileLayer: "
; jstr jls_ce435ebef00f3a59 "Creating GeographicMapCellPositionFactory for TileLayer: "

