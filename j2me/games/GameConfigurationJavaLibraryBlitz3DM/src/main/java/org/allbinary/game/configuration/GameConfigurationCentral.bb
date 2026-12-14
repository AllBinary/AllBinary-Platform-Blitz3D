; jpackage org.allbinary.game.configuration
; jclass GameConfigurationCentral extends Object
; jfield GameConfigurationCentral logUtil SCALE ORIENTATION SENSOR_UPDATE_RATE VIBRATION CHALLENGE_LEVEL COLLIDE_DAMAGE DURABILITY_CHALLENGE_LEVEL SPEED_CHALLENGE_LEVEL ATTACK_CHALLENGE_LEVEL CONTROL_LEVEL PLAYER_INPUT_WAIT SPEED SOUND_VOLUME MAX_GAME_OBJECTS MAX_LAYERS gameControlFidelity
Global GameConfigurationCentral__sinit% = 0
Global GameConfigurationCentral__sv_SINGLETON% = 0
Function GameConfigurationCentral__sget_SINGLETON%()
    GameConfigurationCentral__clinit()
    Return GameConfigurationCentral__sv_SINGLETON
    Return 0
End Function
Function GameConfigurationCentral__sset_SINGLETON%(v%)
    GameConfigurationCentral__clinit()
    GameConfigurationCentral__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function GameConfigurationCentral__clinit%()
    If (GameConfigurationCentral__sinit <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__sinit = 1
    Object__clinit()
    GameConfigurationCentral__sv_SINGLETON = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__initFields%(this%)
    GameConfigurationCentral__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_gameControlFidelity(this, 36)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__s_getInstance_0%()
    GameConfigurationCentral__clinit()
    If (GameConfigurationCentral__sget_SINGLETON() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameConfigurationCentral__sset_SINGLETON(GameConfigurationCentral__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameConfigurationCentral__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__init_0%(this%)
    Local l_smallIntegerSingletonFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__initFields(this)
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_SCALE(this, GameConfiguration__new_4(jr_str(jls_85a7cd587d6142db), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_ORIENTATION(this, GameConfiguration__new_4(jr_str(jls_abbd64f40c34c537), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_SENSOR_UPDATE_RATE(this, GameConfiguration__new_4(jr_str(jls_2a07c57dbebb6e52), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_VIBRATION(this, GameConfiguration__new_4(jr_str(jls_540096148a204396), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_CHALLENGE_LEVEL(this, GameConfiguration__new_4(jr_str(jls_196f2de86b85bb94), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_COLLIDE_DAMAGE(this, GameConfiguration__new_4(jr_str(jls_b70c30de816241ca), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_DURABILITY_CHALLENGE_LEVEL(this, GameConfiguration__new_4(jr_str(jls_2b662733c79b3029), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_SPEED_CHALLENGE_LEVEL(this, GameConfiguration__new_4(jr_str(jls_d44bcae91711395a), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_ATTACK_CHALLENGE_LEVEL(this, GameConfiguration__new_4(jr_str(jls_799a796e7417a5fb), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 3), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_CONTROL_LEVEL(this, GameConfiguration__new_4(jr_str(jls_0726d6b966be66ac), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 5), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_PLAYER_INPUT_WAIT(this, GameConfiguration__new_4(jr_str(jls_2c5da76aaca46b8c), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 5), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_SPEED(this, GameConfiguration__new_4(jr_str(jls_48c68d2697936581), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 5), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_SOUND_VOLUME(this, GameConfiguration__new_4(jr_str(jls_7d8965d3c3c85f91), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 6), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_MAX_GAME_OBJECTS(this, GameConfiguration__new_4(jr_str(jls_866dc574a30456f9), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 20), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 50)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationCentral__uset_MAX_LAYERS(this, GameConfiguration__new_4(jr_str(jls_c0406f395db64b2a), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 20), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 1), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 50)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__new_0%()
    Local this%
    GameConfigurationCentral__clinit()
    this = jnew(jcid_GameConfigurationCentral, jsize_GameConfigurationCentral)
    GameConfigurationCentral__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameConfigurationCentral__m_load_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_commonStrings%, l_smallIntegerSingletonFactory%, l_keyValuePersistance%
    Local l_list%, l_hashtable%, l_anyType%, l_value%, jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyValuePersistance = GameConfigurationPersistanceSingleton__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_keyValuePersistance)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_loadAll_1__hO__xAbeClientInformationInterface(l_keyValuePersistance, l_abeClientInformation)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getIds_0(l_keyValuePersistance)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(l_list) > 0) Then
            l_hashtable = jm_get_1__hI(l_keyValuePersistance, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_anyType = jm_getName_0(GameConfigurationCentral__uget_SCALE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_get_1__hO__xAny(l_hashtable, l_anyType)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setValue_1__hU(GameConfigurationCentral__uget_SCALE(this), jm_getAt_1__hI(l_smallIntegerSingletonFactory, jm_intValue_0(Integer__s_valueOfString_1(l_value))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(GameConfigurationCentral__uget_logUtil(this), jr_str(jls_6a972316c88c6e97), this, jgetf_LOAD(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(GameConfigurationCentral__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_LOAD(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__m_setGameControlFidelity_1__pI%(this%, p_gameControlFidelity%)
    Local l_gameControlFidelity%
    l_gameControlFidelity = p_gameControlFidelity
    GameConfigurationCentral__uset_gameControlFidelity(this, l_gameControlFidelity)
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__m_getGameControlFidelity_0%(this%)
    Return GameConfigurationCentral__uget_gameControlFidelity(this)
    Return 0
    Return 0
End Function
Function GameConfigurationCentral__m_toString_0%(this%)
    Local l_stringBuffer%, l_commonStrings%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_SCALE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_SCALE(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_ORIENTATION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_ORIENTATION(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_SENSOR_UPDATE_RATE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_SENSOR_UPDATE_RATE(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_VIBRATION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_VIBRATION(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_CHALLENGE_LEVEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_CHALLENGE_LEVEL(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_COLLIDE_DAMAGE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_COLLIDE_DAMAGE(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_DURABILITY_CHALLENGE_LEVEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_DURABILITY_CHALLENGE_LEVEL(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_SPEED_CHALLENGE_LEVEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_SPEED_CHALLENGE_LEVEL(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_ATTACK_CHALLENGE_LEVEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_ATTACK_CHALLENGE_LEVEL(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_CONTROL_LEVEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_CONTROL_LEVEL(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_SPEED(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_SPEED(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_MAX_GAME_OBJECTS(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_MAX_GAME_OBJECTS(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(GameConfigurationCentral__uget_MAX_LAYERS(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUALS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(GameConfigurationCentral__uget_MAX_LAYERS(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_0726d6b966be66ac "Control Fidelity"
; jstr jls_196f2de86b85bb94 "Global Challenge Level"
; jstr jls_2a07c57dbebb6e52 "Sensor Update Rate"
; jstr jls_2b662733c79b3029 "Enemy Durability Challenge Level"
; jstr jls_2c5da76aaca46b8c "Input Wait"
; jstr jls_48c68d2697936581 "Game Speed (Device Specific)"
; jstr jls_540096148a204396 "Vibration"
; jstr jls_6a972316c88c6e97 "No Game Configuration To Load"
; jstr jls_799a796e7417a5fb "Enemy Attack Challenge Level"
; jstr jls_7d8965d3c3c85f91 "Sound Volume"
; jstr jls_85a7cd587d6142db "Scale"
; jstr jls_866dc574a30456f9 "Max Game Objects"
; jstr jls_abbd64f40c34c537 "Orientation"
; jstr jls_b70c30de816241ca "Collide Damage Challenge Level"
; jstr jls_c0406f395db64b2a "Max Layers"
; jstr jls_d44bcae91711395a "Enemy Speed Challenge Level"

