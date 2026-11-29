; jpackage org.allbinary.business.installer
; jclass InitializerData extends Object
; jfield InitializerData DBUSER DBPASSWORD ADMINJDBCDRIVER ADMINSCHEMA ADMINSERVER ADMINPORT CUSTOMERJDBCDRIVER CUSTOMERNAME CUSTOMERUSERNAME CUSTOMERPASSWORD CUSTOMERSCHEMA CUSTOMERSERVER CUSTOMERPORT HISTORYJDBCDRIVER HISTORYNAME HISTORYUSERNAME HISTORYPASSWORD HISTORYSCHEMA HISTORYSERVER HISTORYPORT LOGJDBCDRIVER LOGNAME LOGUSERNAME LOGPASSWORD LOGSCHEMA LOGSERVER LOGPORT INVENTORYJDBCDRIVER INVENTORYNAME INVENTORYUSERNAME INVENTORYPASSWORD INVENTORYSCHEMA INVENTORYSERVER INVENTORYPORT STATICPAGESJDBCDRIVER STATICPAGESNAME STATICPAGESUSERNAME STATICPAGESPASSWORD STATICPAGESSCHEMA STATICPAGESSERVER STATICPAGESPORT
Global InitializerData__sinit% = 0
Global InitializerData__sv_instance% = 0
Function InitializerData__sget_instance%()
    InitializerData__clinit()
    Return InitializerData__sv_instance
    Return 0
End Function
Function InitializerData__sset_instance%(v%)
    InitializerData__clinit()
    InitializerData__sv_instance = v
    Return v
    Return 0
End Function
Function InitializerData__clinit%()
    If (InitializerData__sinit <> 0) Then
        Return 0
    EndIf
    InitializerData__sinit = 1
    Object__clinit()
    InitializerData__sv_instance = InitializerData__new_0()
    Return 0
    Return 0
End Function
Function InitializerData__initFields%(this%)
    InitializerData__uset_DBUSER(this, jr_str(jls_69993b52e5a2f86c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_DBPASSWORD(this, jr_str(jls_ca9ad1b17433cb99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_ADMINJDBCDRIVER(this, jr_str(jls_d947072724b0f3f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_ADMINSCHEMA(this, jr_str(jls_22c9f09c5819917a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_ADMINSERVER(this, jr_str(jls_48894f24d47f6a20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_ADMINPORT(this, jr_str(jls_df28c0785bcaa765))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERJDBCDRIVER(this, jr_str(jls_06e0b65928ecd568))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERNAME(this, jr_str(jls_6fb8383729085212))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERUSERNAME(this, jr_str(jls_9d6f80b3db36c065))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERPASSWORD(this, jr_str(jls_337772978466f8b3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERSCHEMA(this, jr_str(jls_a7a7c735ba762c8d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERSERVER(this, jr_str(jls_d4ba243dabe9b88e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_CUSTOMERPORT(this, jr_str(jls_5ed4eeb6959580b5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYJDBCDRIVER(this, jr_str(jls_577dce28b2798208))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYNAME(this, jr_str(jls_b688ca3573842f0e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYUSERNAME(this, jr_str(jls_2492fb0acbd35051))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYPASSWORD(this, jr_str(jls_6fff903736c3dd2b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYSCHEMA(this, jr_str(jls_6fbd1c1209489f4c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYSERVER(this, jr_str(jls_4c66f56069bfbcf8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_HISTORYPORT(this, jr_str(jls_5122b2855acce0a8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGJDBCDRIVER(this, jr_str(jls_519d582fcb67e353))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGNAME(this, jr_str(jls_ce02ee4226da628e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGUSERNAME(this, jr_str(jls_d5ed0368d8d497d5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGPASSWORD(this, jr_str(jls_32cd2ae2d0f9b0f9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGSCHEMA(this, jr_str(jls_60ab8e888cc56edf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGSERVER(this, jr_str(jls_f864c43f09b2e6af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_LOGPORT(this, jr_str(jls_e7d3f17f46ce6cbc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYJDBCDRIVER(this, jr_str(jls_56e17f65647ef49c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYNAME(this, jr_str(jls_04296390ff0464ee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYUSERNAME(this, jr_str(jls_9b82d73b7706f91a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYPASSWORD(this, jr_str(jls_640cd607feb787ac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYSCHEMA(this, jr_str(jls_f5e7ab70a4ca09bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYSERVER(this, jr_str(jls_915119eb28f3e952))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_INVENTORYPORT(this, jr_str(jls_bc36242d42b454fa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESJDBCDRIVER(this, jr_str(jls_d3cb2d0d91a6dc71))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESNAME(this, jr_str(jls_ad8515cf9b297811))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESUSERNAME(this, jr_str(jls_aaf1eac0bc31e439))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESPASSWORD(this, jr_str(jls_c143d413f0e53666))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESSCHEMA(this, jr_str(jls_6d7aa8f578b64849))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESSERVER(this, jr_str(jls_51375b030ffb78f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializerData__uset_STATICPAGESPORT(this, jr_str(jls_c5f4d731783cc33d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializerData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InitializerData__initFields(this)
    Return 0
End Function
Function InitializerData__new_0%()
    Local this%
    InitializerData__clinit()
    this = jnew(jcid_InitializerData, jsize_InitializerData)
    InitializerData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitializerData__s_getInstance_0%()
    InitializerData__clinit()
    Return InitializerData__sget_instance()
    Return 0
    Return 0
End Function
Function InitializerData__m_getJdbcDriverSolutionInfo_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_971a1e30e1750ea4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7614ebb5d37e92a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e87dfa40898a005b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c026cc325251142f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_475ec889cbb98147))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_459125f85c58c1ec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7465a01b49f8863d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_92b39b3d14841c7b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_95fb73f2738457a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_04296390ff0464ee "INVENTORYNAME"
; jstr jls_06e0b65928ecd568 "CUSTOMER_JDBCDRIVER"
; jstr jls_22c9f09c5819917a "ADMINSCHEMA"
; jstr jls_2492fb0acbd35051 "HISTORYUSERNAME"
; jstr jls_32cd2ae2d0f9b0f9 "LOGPASSWORD"
; jstr jls_337772978466f8b3 "CUSTOMERPASSWORD"
; jstr jls_459125f85c58c1ec "2. The JDBC driver you specified does not exit.<br/>"
; jstr jls_475ec889cbb98147 "Solution 3: Add the JDBC driver to the WEB-INF/lib directory where you installed this webapp.<br/>"
; jstr jls_48894f24d47f6a20 "ADMINSERVER"
; jstr jls_4c66f56069bfbcf8 "HISTORYSERVER"
; jstr jls_5122b2855acce0a8 "HISTORYPORT"
; jstr jls_51375b030ffb78f5 "STATICPAGESSERVER"
; jstr jls_519d582fcb67e353 "LOG_JDBCDRIVER"
; jstr jls_56e17f65647ef49c "INVENTORY_JDBCDRIVER"
; jstr jls_577dce28b2798208 "HISTORY_JDBCDRIVER"
; jstr jls_5ed4eeb6959580b5 "CUSTOMERPORT"
; jstr jls_60ab8e888cc56edf "LOGSCHEMA"
; jstr jls_640cd607feb787ac "INVENTORYPASSWORD"
; jstr jls_69993b52e5a2f86c "DBUSER"
; jstr jls_6d7aa8f578b64849 "STATICPAGESSCHEMA"
; jstr jls_6fb8383729085212 "CUSTOMERNAME"
; jstr jls_6fbd1c1209489f4c "HISTORYSCHEMA"
; jstr jls_6fff903736c3dd2b "HISTORYPASSWORD"
; jstr jls_7465a01b49f8863d "Solution: Get a JDBC driver. <br/>"
; jstr jls_7614ebb5d37e92a3 "1. A JDBC driver you specified is not in your classpath.<br/>"
; jstr jls_915119eb28f3e952 "INVENTORYSERVER"
; jstr jls_92b39b3d14841c7b "3. The JDBC driver you specified is not valid.<br/>"
; jstr jls_95fb73f2738457a9 "Solution: Use a valid JDBC driver.<p/>"
; jstr jls_971a1e30e1750ea4 "The following describes the possible problems and solutions regarding the Jdbc Driver error(s):<p/>"
; jstr jls_9b82d73b7706f91a "INVENTORYUSERNAME"
; jstr jls_9d6f80b3db36c065 "CUSTOMERUSERNAME"
; jstr jls_a7a7c735ba762c8d "CUSTOMERSCHEMA"
; jstr jls_aaf1eac0bc31e439 "STATICPAGESUSERNAME"
; jstr jls_ad8515cf9b297811 "STATICPAGESNAME"
; jstr jls_b688ca3573842f0e "HISTORYNAME"
; jstr jls_bc36242d42b454fa "INVENTORYPORT"
; jstr jls_c026cc325251142f "Solution 2: Add the directory that contains the JDBC driver to the classpath.<br/>"
; jstr jls_c143d413f0e53666 "STATICPAGESPASSWORD"
; jstr jls_c5f4d731783cc33d "STATICPAGESPORT"
; jstr jls_ca9ad1b17433cb99 "DBPASSWORD"
; jstr jls_ce02ee4226da628e "LOGNAME"
; jstr jls_d3cb2d0d91a6dc71 "STATICPAGES_JDBCDRIVER"
; jstr jls_d4ba243dabe9b88e "CUSTOMERSERVER"
; jstr jls_d5ed0368d8d497d5 "LOGUSERNAME"
; jstr jls_d947072724b0f3f5 "ADMIN_JDBCDRIVER"
; jstr jls_df28c0785bcaa765 "ADMINPORT"
; jstr jls_e7d3f17f46ce6cbc "LOGPORT"
; jstr jls_e87dfa40898a005b "Solution 1: Move the JDBC driver into any directory specified in the existing classpath. <br/>"
; jstr jls_f5e7ab70a4ca09bf "INVENTORYSCHEMA"
; jstr jls_f864c43f09b2e6af "LOGSERVER"

