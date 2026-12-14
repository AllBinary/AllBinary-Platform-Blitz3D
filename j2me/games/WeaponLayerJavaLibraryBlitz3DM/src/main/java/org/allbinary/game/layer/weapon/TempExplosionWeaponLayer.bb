; jpackage org.allbinary.game.layer.weapon
; jclass TempExplosionWeaponLayer extends SimpleWeaponLayer
; jfield TempExplosionWeaponLayer weaponProperties timeDelayHelper
Global TempExplosionWeaponLayer__sinit% = 0
Function TempExplosionWeaponLayer__clinit%()
    If (TempExplosionWeaponLayer__sinit <> 0) Then
        Return 0
    EndIf
    TempExplosionWeaponLayer__sinit = 1
    SimpleWeaponLayer__clinit()
    Return 0
    Return 0
End Function
Function TempExplosionWeaponLayer__initFields%(this%)
    TempExplosionWeaponLayer__uset_weaponProperties(this, WeaponProperties__new_5(($FFFFFFFF), ($FFFFFFFF), 0, 1000, jr_i16(0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TempExplosionWeaponLayer__uset_timeDelayHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TempExplosionWeaponLayer__init_6%(this%, p_name%, p_movement%, p_animationInterface%, p_rectangle%, p_viewPosition%, p_timeDelay%)
    Local l_name%, l_movement%, l_animationInterface%, l_rectangle%, l_viewPosition%, l_timeDelay%
    l_name = p_name
    l_movement = p_movement
    l_animationInterface = p_animationInterface
    l_rectangle = p_rectangle
    l_viewPosition = p_viewPosition
    l_timeDelay = p_timeDelay
    SimpleWeaponLayer__init_8(this, l_name, RemoteInfo__sget_REMOTE_INFO(), ($FFFFFFFF), l_movement, l_animationInterface, SimpleWeaponLayer__s_createDestroyed_0(), l_rectangle, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TempExplosionWeaponLayer__initFields(this)
    jsetf_delay(TempExplosionWeaponLayer__uget_timeDelayHelper(this), l_timeDelay)
    Return 0
    Return 0
End Function
Function TempExplosionWeaponLayer__new_6%(p_name%, p_movement%, p_animationInterface%, p_rectangle%, p_viewPosition%, p_timeDelay%)
    Local this%
    TempExplosionWeaponLayer__clinit()
    this = jnew(jcid_TempExplosionWeaponLayer, jsize_TempExplosionWeaponLayer)
    TempExplosionWeaponLayer__init_6(this, p_name, p_movement, p_animationInterface, p_rectangle, p_viewPosition, p_timeDelay)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TempExplosionWeaponLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isTime_1__hL(TempExplosionWeaponLayer__uget_timeDelayHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        jm_collide_2__hOO(jm_getCollidableInferface_0(this), this, this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        TempExplosionWeaponLayer__uset_totalDamage(this, (jm_getInitDamage_0(this) + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    SimpleWeaponLayer__m_processTick_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

