; jpackage org.allbinary.game.layer
; jclass RTSLayerUtil extends Object
; jfield RTSLayerUtil logUtil groupCommonFactory MAX_RELOAD_TIME
Global RTSLayerUtil__sinit% = 0
Global RTSLayerUtil__sv_instance% = 0
Function RTSLayerUtil__sget_instance%()
    RTSLayerUtil__clinit()
    Return RTSLayerUtil__sv_instance
    Return 0
End Function
Function RTSLayerUtil__sset_instance%(v%)
    RTSLayerUtil__clinit()
    RTSLayerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function RTSLayerUtil__clinit%()
    If (RTSLayerUtil__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerUtil__sinit = 1
    Object__clinit()
    RTSLayerUtil__sv_instance = RTSLayerUtil__new_0()
    Return 0
    Return 0
End Function
Function RTSLayerUtil__initFields%(this%)
    RTSLayerUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerUtil__uset_groupCommonFactory(this, GroupCommonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerUtil__uset_MAX_RELOAD_TIME(this, jldiv(Integer__sget_MAX_VALUE(), 100000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSLayerUtil__initFields(this)
    Return 0
End Function
Function RTSLayerUtil__new_0%()
    Local this%
    RTSLayerUtil__clinit()
    this = jnew(jcid_RTSLayerUtil, jsize_RTSLayerUtil)
    RTSLayerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerUtil__s_getInstance_0%()
    RTSLayerUtil__clinit()
    Return RTSLayerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_createWeaponProperties_3__pOII%(this%, p_weaponProperties%, p_currentLevel%, p_lastLevel%)
    Local l_weaponProperties%, l_currentLevel%, l_lastLevel%, l_reloadTime%, l_newWeaponProperties%
    l_weaponProperties = p_weaponProperties
    l_currentLevel = p_currentLevel
    l_lastLevel = p_lastLevel
    l_reloadTime = jm_getReloadTime_0(l_weaponProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_lastLevel > l_currentLevel) Then
        l_reloadTime = (l_reloadTime + 50)
    ElseIf (l_lastLevel < l_currentLevel) Then
        l_reloadTime = (l_reloadTime - 50)
    EndIf
    l_newWeaponProperties = WeaponProperties__new_5(l_reloadTime, jm_getTargetingTime_0(l_weaponProperties), jm_getUnscaled_0(jm_getSpeed_0(l_weaponProperties)), (jidiv(jm_getDamage_0(l_weaponProperties), l_lastLevel) * l_currentLevel), jm_getDissipation_0(l_weaponProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newWeaponProperties
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_downgrade_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%, l_partInterfaceArray%, l_size%, l_partInterface%, l_index%, jfirst_N80816%
    l_rtsLayer = p_rtsLayer
    jm_setLevel_1__hI(l_rtsLayer, (jm_getLevel_0(l_rtsLayer) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_partInterface = 0
    l_index = l_size
    jfirst_N80816 = 1
    Repeat
        jfirst_N80816 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_partInterface = jr_aget(l_partInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setWeaponProperties_1__hO(l_partInterface, jm_createWeaponProperties_3__hUII(this, jm_getWeaponProperties_0(l_partInterface), jm_getLevel_0(l_rtsLayer), (jm_getLevel_0(l_rtsLayer) + 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_select_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_upgrade_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%, l_partInterfaceArray%, l_size%, l_partInterface%, l_index%, jfirst_N81270%
    l_rtsLayer = p_rtsLayer
    jm_setLevel_1__hI(l_rtsLayer, (jm_getLevel_0(l_rtsLayer) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_partInterface = 0
    l_index = l_size
    jfirst_N81270 = 1
    Repeat
        jfirst_N81270 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_partInterface = jr_aget(l_partInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setWeaponProperties_1__hO(l_partInterface, jm_createWeaponProperties_3__hUII(this, jm_getWeaponProperties_0(l_partInterface), jm_getLevel_0(l_rtsLayer), (jm_getLevel_0(l_rtsLayer) - 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_select_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_getCostExponential_1__pL%(this%, p_cost%)
    Local l_cost%
    l_cost = p_cost
    Return (jldiv((((l_cost * l_cost) * l_cost)), ((l_cost * 1000))))
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_getWeaponPropertiesCost_1__pO%(this%, p_weaponProperties%)
    Local l_weaponProperties%, l_cost%
    l_weaponProperties = p_weaponProperties
    l_cost = (((jm_getDamage_0(l_weaponProperties) + jm_getRange_0(l_weaponProperties)) + (jlshr((jldiv(RTSLayerUtil__uget_MAX_RELOAD_TIME(this), jm_getReloadTime_0(l_weaponProperties))), 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cost = jm_getCostExponential_1__hL(this, l_cost)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_cost
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_getCost_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%, l_total%, l_partInterfaceArray%, l_size%, l_partInterface%, l_weaponProperties%
    Local l_index%, jfirst_N82160%
    l_rtsLayer = p_rtsLayer
    l_total = 0
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_partInterface = 0
    l_weaponProperties = 0
    l_index = (l_size - 1)
    jfirst_N82160 = 1
    Repeat
        If (Not jfirst_N82160) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N82160 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_partInterface = jr_aget(l_partInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_weaponProperties = jm_getWeaponProperties_0(l_partInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_total = (l_total + jm_getWeaponPropertiesCost_1__hO__xWeaponProperties(this, l_weaponProperties))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_total
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_getDowngradeCost_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%, l_partInterfaceArray%, l_size%, l_downgradeCost%, l_partInterface%, l_weaponProperties%
    Local l_downgradeWeaponCost%, l_currentWeaponCost%, l_index%, jfirst_N82650%
    l_rtsLayer = p_rtsLayer
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_downgradeCost = 0
    l_partInterface = 0
    l_weaponProperties = 0
    l_downgradeWeaponCost = 0
    l_currentWeaponCost = 0
    l_index = (l_size - 1)
    jfirst_N82650 = 1
    Repeat
        If (Not jfirst_N82650) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N82650 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_partInterface = jr_aget(l_partInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_weaponProperties = jm_getWeaponProperties_0(l_partInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_downgradeWeaponCost = jm_getWeaponPropertiesCost_1__hO(this, jm_createWeaponProperties_3__hOII__xWeaponProperties_int_int(this, l_weaponProperties, (jm_getLevel_0(l_rtsLayer) - 1), jm_getLevel_0(l_rtsLayer)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_currentWeaponCost = jm_getWeaponPropertiesCost_1__hO__xWeaponProperties(this, l_weaponProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_downgradeCost = (l_downgradeCost + ((l_currentWeaponCost - l_downgradeWeaponCost)))
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_downgradeCost = jidiv((l_downgradeCost * 9), 10)
    jm_putF_3__hSOS(RTSLayerUtil__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_85bf633742036c95)), l_downgradeCost)), this, jr_str(jls_62bc00694b2b30cb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_downgradeCost
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_getUpgradeCost_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%, l_upgradeCost%, l_partInterfaceArray%, l_size%, l_partInterface%, l_weaponProperties%
    Local l_upgradedWeaponCost%, l_currentWeaponCost%, l_index%, jfirst_N83413%
    l_rtsLayer = p_rtsLayer
    l_upgradeCost = 0
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_partInterface = 0
    l_weaponProperties = 0
    l_upgradedWeaponCost = 0
    l_currentWeaponCost = 0
    l_index = (l_size - 1)
    jfirst_N83413 = 1
    Repeat
        If (Not jfirst_N83413) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N83413 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_partInterface = jr_aget(l_partInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_weaponProperties = jm_getWeaponProperties_0(l_partInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_upgradedWeaponCost = jm_getWeaponPropertiesCost_1__hO(this, jm_createWeaponProperties_3__hOII__xWeaponProperties_int_int(this, l_weaponProperties, (jm_getLevel_0(l_rtsLayer) + 1), jm_getLevel_0(l_rtsLayer)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_currentWeaponCost = jm_getWeaponPropertiesCost_1__hO__xWeaponProperties(this, l_weaponProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_upgradeCost = (l_upgradeCost + ((l_upgradedWeaponCost - l_currentWeaponCost)))
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RTSLayerUtil__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_85bf633742036c95)), l_upgradeCost)), this, jr_str(jls_4369a5b413406c34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_upgradeCost
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_destroyAndClear_1__pO%(this%, p_list%)
    Local l_list%, l_rtsLayer%, l_index%, jfirst_N83932%
    l_list = p_list
    l_rtsLayer = 0
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N83932 = 1
    Repeat
        If (Not jfirst_N83932) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N83932 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setDestroyed_1__hZ(l_rtsLayer, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerUtil__m_createFakeRTSLayerHashtable_1__pO%(this%, p_baseRaceTrackGeographicMap%)
    Local l_baseRaceTrackGeographicMap%, l_hashtable%, l_layerManager%, jt_0%, jt_1%
    l_baseRaceTrackGeographicMap = p_baseRaceTrackGeographicMap
    l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerManager = FakeLayerManager__new_1(GameInfo__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_layerManager
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, l_baseRaceTrackGeographicMap)
    jm_setGeographicMapInterface_1__hA__xBasicGeographicMapA(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUO(l_hashtable, AllBinaryGameLayerManager__sget_ID(), l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashtable, jgetf_NAME(DirectionFactory__s_getInstance_0()), jgetf_LEFT(DirectionFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(l_hashtable, jgetf_ID(RTSLayerUtil__uget_groupCommonFactory(this)), jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function
; jstr jls_4369a5b413406c34 "getUpgradeCost"
; jstr jls_62bc00694b2b30cb "getDowngradeCost"
; jstr jls_85bf633742036c95 "Total Cost: "

