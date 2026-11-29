; jpackage org.allbinary.logic.io.file
; jclass CommonDataFileStrings extends Object
; jfield CommonDataFileStrings XML _XML JSON _JSON XSL _XSL JAVA _JAVA KT _KT TS _TS JS _JS CPP _CPP H _H PY _PY GO _GO CS _CS ADB _ADB ADS _ADS ADA _ADA RUST _RUST C _C CSHARP _CSHARP ERL _ERL HS _HS HX _HX LUA _LUA PAS _PAS ML _ML PL _PL RB _RB ZIG _ZIG PM _PM KTS _KTS CBL _CBL COB _COB F90 _F90 F _F DART _DART EX _EX EXS _EXS M _M SWIFT _SWIFT ASM _ASM S _S NIM _NIM VALA _VALA LISP _LISP RKT _RKT SCM _SCM AS _AS OBX _OBX SCALA _SCALA GROOVY _GROOVY JL _JL TCL _TCL WREN _WREN JANET _JANET GR _GR ELM _ELM KOTLIN TYPESCRIPT JAVASCRIPT C_PLUS_PLUS PYTHON C_SHARP RUST_NAME RUBY PERL OBJECT_PASCAL OCAML HASKELL HAXE ERLANG COBOL FORTRAN ELIXIR OBJECTIVE_C RACKET SCHEME ACTIONSCRIPT OBERON_PLUS JULIA GRAIN CPLUSPLUS GOLANG CSHARP_ALIAS C23 PASCAL OBJECT_PASCAL_ALIAS OBJC OBJECTIVE_C_ALIAS ASSEMBLY COMMON_LISP OBERON OBERON_PLUS_ALIAS KT_SHORT_NAME TS_SHORT_NAME JS_SHORT_NAME CPP_SHORT_NAME PY_SHORT_NAME GO_SHORT_NAME CS_SHORT_NAME ADA_SHORT_NAME RUST_SHORT_NAME LUA_SHORT_NAME C_SHORT_NAME ZIG_SHORT_NAME RB_SHORT_NAME PL_SHORT_NAME PAS_SHORT_NAME ML_SHORT_NAME HS_SHORT_NAME HX_SHORT_NAME ERL_SHORT_NAME CBL_SHORT_NAME F90_SHORT_NAME DART_SHORT_NAME EX_SHORT_NAME OBJC_SHORT_NAME SWIFT_SHORT_NAME ASM_SHORT_NAME NIM_SHORT_NAME VALA_SHORT_NAME LISP_SHORT_NAME RKT_SHORT_NAME SCM_SHORT_NAME AS_SHORT_NAME OBX_SHORT_NAME SCALA_SHORT_NAME GROOVY_SHORT_NAME JL_SHORT_NAME TCL_SHORT_NAME WREN_SHORT_NAME JANET_SHORT_NAME GR_SHORT_NAME ELM_SHORT_NAME UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global CommonDataFileStrings__sinit% = 0
Global CommonDataFileStrings__sv_instance% = 0
Function CommonDataFileStrings__sget_instance%()
    CommonDataFileStrings__clinit()
    Return CommonDataFileStrings__sv_instance
    Return 0
End Function
Function CommonDataFileStrings__sset_instance%(v%)
    CommonDataFileStrings__clinit()
    CommonDataFileStrings__sv_instance = v
    Return v
    Return 0
End Function
Function CommonDataFileStrings__clinit%()
    If (CommonDataFileStrings__sinit <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__sinit = 1
    Object__clinit()
    CommonDataFileStrings__sv_instance = CommonDataFileStrings__new_0()
    Return 0
    Return 0
End Function
Function CommonDataFileStrings__initFields%(this%)
    CommonDataFileStrings__uset_XML(this, jr_str(jls_0f635d0e0f3874ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__XML(this, jr_str(jls_4e9f6c7fdef327a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JSON(this, jr_str(jls_466deec76ecdf5fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__JSON(this, jr_str(jls_cc8f0c0e5a5cef9b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_XSL(this, jr_str(jls_4204e4de3fc1f8bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__XSL(this, jr_str(jls_b3070ec680a05a27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JAVA(this, jr_str(jls_93f725a07423fe1c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__JAVA(this, jr_str(jls_c13638446be2ff22))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_KT(this, jr_str(jls_06e336587b9034e8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__KT(this, jr_str(jls_448ce434b69c6cd2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_TS(this, jr_str(jls_4d682ec4eed27c53))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__TS(this, jr_str(jls_6c9d84309d23da06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JS(this, jr_str(jls_32981a13284db7a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__JS(this, jr_str(jls_9af3ebebe4a0f2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CPP(this, jr_str(jls_2c5f2cba9af7f929))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__CPP(this, jr_str(jls_893e118ae24cb95f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_H(this, jr_str(jls_2510c39011c5be70))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__H(this, jr_str(jls_1a12035517ed9cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PY(this, jr_str(jls_dfed5bc177b87ab3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__PY(this, jr_str(jls_1a40f6fd617577d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GO(this, jr_str(jls_34d1f91fb2e514b8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__GO(this, jr_str(jls_658bab5fa90fe39b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CS(this, jr_str(jls_95cc64dd2825f9df))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__CS(this, jr_str(jls_26da4b4022557204))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ADB(this, jr_str(jls_3fdf7ff211eec1dd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ADB(this, jr_str(jls_7230819c8e078d64))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ADS(this, jr_str(jls_2deb000b57bfac9d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ADS(this, jr_str(jls_2fd07225f3cc54dd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ADA(this, jr_str(jls_8c8d357b5e872bba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ADA(this, jr_str(jls_974c9ac2ea02e1dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RUST(this, jr_str(jls_3a2d7564baee7918))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__RUST(this, jr_str(jls_a356e8c600f81e4c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_C(this, jr_str(jls_4a8a08f09d37b737))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__C(this, jr_str(jls_718e6432f4f16bc1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CSHARP(this, jr_str(jls_95cc64dd2825f9df))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__CSHARP(this, jr_str(jls_26da4b4022557204))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ERL(this, jr_str(jls_a636bcf354a837fb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ERL(this, jr_str(jls_65537cff340d612a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_HS(this, jr_str(jls_789406d01073ca17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__HS(this, jr_str(jls_065e3606829cee31))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_HX(this, jr_str(jls_302b1c28b9cecf53))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__HX(this, jr_str(jls_cd73dcff5d77a5e5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_LUA(this, jr_str(jls_f8dbbbdb3b80b4f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__LUA(this, jr_str(jls_783730aa15888b20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PAS(this, jr_str(jls_cd0acfe085eeb0f8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__PAS(this, jr_str(jls_3ffdef9f7391313d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ML(this, jr_str(jls_9830e1f81f623b33))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ML(this, jr_str(jls_f5a6bf51470e7af8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PL(this, jr_str(jls_288404204e3d4522))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__PL(this, jr_str(jls_402b61aa03c68b3e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RB(this, jr_str(jls_9e3f4f69757d07f6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__RB(this, jr_str(jls_cca5d6e27163a292))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ZIG(this, jr_str(jls_238b8d81fb0e0f03))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ZIG(this, jr_str(jls_c3b86d4a7b949762))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PM(this, jr_str(jls_5109d85d95fece78))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__PM(this, jr_str(jls_c9d5289b642b53d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_KTS(this, jr_str(jls_173a89986ca2440c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__KTS(this, jr_str(jls_a126938e81ed02e7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CBL(this, jr_str(jls_a0ac1dcc87f7ea35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__CBL(this, jr_str(jls_34a0b988bc3fc491))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_COB(this, jr_str(jls_386685f06beecb9f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__COB(this, jr_str(jls_2b0068e64db93db8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_F90(this, jr_str(jls_288ce0cf37b3fe8d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__F90(this, jr_str(jls_93a398871e8ab5b0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_F(this, jr_str(jls_8fa14cdd754f91cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__F(this, jr_str(jls_080140a463ef48d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_DART(this, jr_str(jls_bb14127678960fae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__DART(this, jr_str(jls_fea2914e56d7102f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_EX(this, jr_str(jls_54d54a126a783bc9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__EX(this, jr_str(jls_e7a106f82901bc33))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_EXS(this, jr_str(jls_bc5c47b2bca00caa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__EXS(this, jr_str(jls_43b991f975f10f10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_M(this, jr_str(jls_6f8f57715090da26))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__M(this, jr_str(jls_659f980de7c59f59))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SWIFT(this, jr_str(jls_818056dbd7e20124))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__SWIFT(this, jr_str(jls_ce6fd7d7bd6d7526))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ASM(this, jr_str(jls_7c5cc52fdb69c634))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ASM(this, jr_str(jls_9eaa46a5a71b34ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_S(this, jr_str(jls_03c7c0ace395d801))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__S(this, jr_str(jls_df679be21aaee246))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_NIM(this, jr_str(jls_51aaf9dbcf1c573b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__NIM(this, jr_str(jls_823f74ea0e79df7b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_VALA(this, jr_str(jls_42a66579c73d9707))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__VALA(this, jr_str(jls_4f22591ef529511b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_LISP(this, jr_str(jls_42b1b216b90df3e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__LISP(this, jr_str(jls_a1332709116693dd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RKT(this, jr_str(jls_10547896b5ec87e5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__RKT(this, jr_str(jls_9172355f8fdcb611))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SCM(this, jr_str(jls_7b3a7a628c6e84b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__SCM(this, jr_str(jls_e1dba91e0b57fc67))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_AS(this, jr_str(jls_f970e2767d0cfe75))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__AS(this, jr_str(jls_76d9fd4252c9a67c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBX(this, jr_str(jls_bebe09112fa39f76))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__OBX(this, jr_str(jls_0b2e1e42c39addcc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SCALA(this, jr_str(jls_baad2c48e66fbc14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__SCALA(this, jr_str(jls_27e2bde94600a53c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GROOVY(this, jr_str(jls_5f202e7ab75f00af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__GROOVY(this, jr_str(jls_c8bf847fe0b4c08e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JL(this, jr_str(jls_54768df6eeb13e17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__JL(this, jr_str(jls_920c6e33c63b403e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_TCL(this, jr_str(jls_dd5b959833e219c3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__TCL(this, jr_str(jls_54a8abc247260625))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_WREN(this, jr_str(jls_ea29795835fe753a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__WREN(this, jr_str(jls_9118ba1d3d17e97c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JANET(this, jr_str(jls_bd9115c236b8baae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__JANET(this, jr_str(jls_6c94f94775881c65))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GR(this, jr_str(jls_d692bc40d83423d2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__GR(this, jr_str(jls_1c93e87474695cce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ELM(this, jr_str(jls_9d409b75625b18c4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset__ELM(this, jr_str(jls_8974eac3373d78f8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_KOTLIN(this, jr_str(jls_4fba3bc02b72ee9a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_TYPESCRIPT(this, jr_str(jls_1e35bcba2dba1089))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JAVASCRIPT(this, jr_str(jls_de9b9ed78d7e2e1d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_C_PLUS_PLUS(this, jr_str(jls_6ce809eacf90ba12))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PYTHON(this, jr_str(jls_23eeeb4347bdd26b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_C_SHARP(this, jr_str(jls_240aa2cec4b29c56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RUST_NAME(this, jr_str(jls_72812e30873455dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RUBY(this, jr_str(jls_58e53d1324eef626))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PERL(this, jr_str(jls_f83a0aa1f9ca0f7d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBJECT_PASCAL(this, jr_str(jls_75ee6454e5813bce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OCAML(this, jr_str(jls_6217c07ff169f6ab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_HASKELL(this, jr_str(jls_64e88b02ad08079e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_HAXE(this, jr_str(jls_353fc49fd18e53a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ERLANG(this, jr_str(jls_622c84b69ee448a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_COBOL(this, jr_str(jls_d1048d6b20145217))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_FORTRAN(this, jr_str(jls_56121cc37d7123e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ELIXIR(this, jr_str(jls_74b565865a192cc8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBJECTIVE_C(this, jr_str(jls_5f4e13032956c0d5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RACKET(this, jr_str(jls_98eebfa0127afa6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SCHEME(this, jr_str(jls_41323917ef808943))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ACTIONSCRIPT(this, jr_str(jls_2126126ff5a3202d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBERON_PLUS(this, jr_str(jls_019f19ee86352d7f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JULIA(this, jr_str(jls_c2e285cb33cecdbe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GRAIN(this, jr_str(jls_c773063257201c66))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CPLUSPLUS(this, jr_str(jls_9d8b53df82ebf3b7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GOLANG(this, jr_str(jls_21cc28409729565f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CSHARP_ALIAS(this, jr_str(jls_a20d785dbacb8f41))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_C23(this, jr_str(jls_de118786b5cddc31))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PASCAL(this, jr_str(jls_57c2877c1d84c4b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBJECT_PASCAL_ALIAS(this, jr_str(jls_4123cd64337df347))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBJC(this, jr_str(jls_f36d3843919d2c0a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBJECTIVE_C_ALIAS(this, jr_str(jls_1f2174ca15160877))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ASSEMBLY(this, jr_str(jls_08d5f9e9048e2000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_COMMON_LISP(this, jr_str(jls_0e3f9db2de72dd03))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBERON(this, jr_str(jls_d806fef277ad5fec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBERON_PLUS_ALIAS(this, jr_str(jls_2585d7de769415c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_KT_SHORT_NAME(this, jr_str(jls_ec28e1a7b82831c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_TS_SHORT_NAME(this, jr_str(jls_6a2389c404bc1b33))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JS_SHORT_NAME(this, jr_str(jls_f0324f8c0232f44a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CPP_SHORT_NAME(this, jr_str(jls_db4a39bf594c9fbc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PY_SHORT_NAME(this, jr_str(jls_144033ac5fabe34f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GO_SHORT_NAME(this, jr_str(jls_5f075ae3e1f9d038))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CS_SHORT_NAME(this, jr_str(jls_8b847cfae498e96e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ADA_SHORT_NAME(this, jr_str(jls_1a382809b7c03f68))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RUST_SHORT_NAME(this, jr_str(jls_f5e265d607cb7200))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_LUA_SHORT_NAME(this, jr_str(jls_0ae9478a1db9d1e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_C_SHORT_NAME(this, jr_str(jls_0d61f8370cad1d41))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ZIG_SHORT_NAME(this, jr_str(jls_f1e1f97d13114e86))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RB_SHORT_NAME(this, jr_str(jls_a9548f83764f3733))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PL_SHORT_NAME(this, jr_str(jls_8e4364411aa4681a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_PAS_SHORT_NAME(this, jr_str(jls_f6e51f7f461aeb90))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ML_SHORT_NAME(this, jr_str(jls_1dc685e3bb351630))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_HS_SHORT_NAME(this, jr_str(jls_df7fda987a7c290c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_HX_SHORT_NAME(this, jr_str(jls_c6c23ec3b7cd6e1c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ERL_SHORT_NAME(this, jr_str(jls_53ef0bc0462df46b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_CBL_SHORT_NAME(this, jr_str(jls_fe994323ec74afa0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_F90_SHORT_NAME(this, jr_str(jls_1e46f2e2701a5a0e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_DART_SHORT_NAME(this, jr_str(jls_35900d987289a83a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_EX_SHORT_NAME(this, jr_str(jls_6f6c8086c9cdafb6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBJC_SHORT_NAME(this, jr_str(jls_debd6b4842117b40))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SWIFT_SHORT_NAME(this, jr_str(jls_ae832e9b5bda2699))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ASM_SHORT_NAME(this, jr_str(jls_cf37c17a233d3e68))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_NIM_SHORT_NAME(this, jr_str(jls_e51aa668fe01ecef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_VALA_SHORT_NAME(this, jr_str(jls_84fa3bbe0c2c0a62))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_LISP_SHORT_NAME(this, jr_str(jls_d4f5a33e45ed97b3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_RKT_SHORT_NAME(this, jr_str(jls_1b18d0a927a6ef6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SCM_SHORT_NAME(this, jr_str(jls_96e062a723e29cdb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_AS_SHORT_NAME(this, jr_str(jls_27baf79af932bd15))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_OBX_SHORT_NAME(this, jr_str(jls_5520a69fa21fd647))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_SCALA_SHORT_NAME(this, jr_str(jls_3012dcff1477e1fe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GROOVY_SHORT_NAME(this, jr_str(jls_2d19c57fdd4fdc27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JL_SHORT_NAME(this, jr_str(jls_d384bbfa2b16cec1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_TCL_SHORT_NAME(this, jr_str(jls_21c9118ea5e775ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_WREN_SHORT_NAME(this, jr_str(jls_2b89b6b6f7af4131))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_JANET_SHORT_NAME(this, jr_str(jls_b3b2a915350053dd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_GR_SHORT_NAME(this, jr_str(jls_27791fb46bea15c9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ELM_SHORT_NAME(this, jr_str(jls_3ea724b1b0bdf8ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_UNCRYPTED_EXTENSION(this, CommonDataFileStrings__uget_XML(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonDataFileStrings__uset_ENCRYPTED_EXTENSION(this, jr_str(jls_4911e516e5aa21d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonDataFileStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommonDataFileStrings__initFields(this)
    Return 0
End Function
Function CommonDataFileStrings__new_0%()
    Local this%
    CommonDataFileStrings__clinit()
    this = jnew(jcid_CommonDataFileStrings, jsize_CommonDataFileStrings)
    CommonDataFileStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommonDataFileStrings__s_getInstance_0%()
    CommonDataFileStrings__clinit()
    Return CommonDataFileStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_019f19ee86352d7f "oberon+"
; jstr jls_03c7c0ace395d801 "s"
; jstr jls_065e3606829cee31 ".hs"
; jstr jls_06e336587b9034e8 "kt"
; jstr jls_080140a463ef48d7 ".f"
; jstr jls_08d5f9e9048e2000 "assembly"
; jstr jls_0ae9478a1db9d1e2 "Lua"
; jstr jls_0b2e1e42c39addcc ".obx"
; jstr jls_0d61f8370cad1d41 "C"
; jstr jls_0e3f9db2de72dd03 "common lisp"
; jstr jls_0f635d0e0f3874ff "xml"
; jstr jls_10547896b5ec87e5 "rkt"
; jstr jls_144033ac5fabe34f "Py"
; jstr jls_173a89986ca2440c "kts"
; jstr jls_1a12035517ed9cb2 ".h"
; jstr jls_1a382809b7c03f68 "Ada"
; jstr jls_1a40f6fd617577d6 ".py"
; jstr jls_1b18d0a927a6ef6c "Rkt"
; jstr jls_1c93e87474695cce ".gr"
; jstr jls_1dc685e3bb351630 "Ml"
; jstr jls_1e35bcba2dba1089 "typescript"
; jstr jls_1e46f2e2701a5a0e "F90"
; jstr jls_1f2174ca15160877 "objectivec"
; jstr jls_2126126ff5a3202d "actionscript"
; jstr jls_21c9118ea5e775ef "Tcl"
; jstr jls_21cc28409729565f "golang"
; jstr jls_238b8d81fb0e0f03 "zig"
; jstr jls_23eeeb4347bdd26b "python"
; jstr jls_240aa2cec4b29c56 "c#"
; jstr jls_2510c39011c5be70 "h"
; jstr jls_2585d7de769415c8 "oberonplus"
; jstr jls_26da4b4022557204 ".cs"
; jstr jls_27791fb46bea15c9 "Gr"
; jstr jls_27baf79af932bd15 "As"
; jstr jls_27e2bde94600a53c ".scala"
; jstr jls_288404204e3d4522 "pl"
; jstr jls_288ce0cf37b3fe8d "f90"
; jstr jls_2b0068e64db93db8 ".cob"
; jstr jls_2b89b6b6f7af4131 "Wren"
; jstr jls_2c5f2cba9af7f929 "cpp"
; jstr jls_2d19c57fdd4fdc27 "Groovy"
; jstr jls_2deb000b57bfac9d "ads"
; jstr jls_2fd07225f3cc54dd ".ads"
; jstr jls_3012dcff1477e1fe "Scala"
; jstr jls_302b1c28b9cecf53 "hx"
; jstr jls_32981a13284db7a0 "js"
; jstr jls_34a0b988bc3fc491 ".cbl"
; jstr jls_34d1f91fb2e514b8 "go"
; jstr jls_353fc49fd18e53a0 "haxe"
; jstr jls_35900d987289a83a "Dart"
; jstr jls_386685f06beecb9f "cob"
; jstr jls_3a2d7564baee7918 "rs"
; jstr jls_3ea724b1b0bdf8ff "Elm"
; jstr jls_3fdf7ff211eec1dd "adb"
; jstr jls_3ffdef9f7391313d ".pas"
; jstr jls_402b61aa03c68b3e ".pl"
; jstr jls_4123cd64337df347 "object pascal"
; jstr jls_41323917ef808943 "scheme"
; jstr jls_4204e4de3fc1f8bf "xsl"
; jstr jls_42a66579c73d9707 "vala"
; jstr jls_42b1b216b90df3e3 "lisp"
; jstr jls_43b991f975f10f10 ".exs"
; jstr jls_448ce434b69c6cd2 ".kt"
; jstr jls_466deec76ecdf5fc "json"
; jstr jls_4911e516e5aa21d3 "abd"
; jstr jls_4a8a08f09d37b737 "c"
; jstr jls_4d682ec4eed27c53 "ts"
; jstr jls_4e9f6c7fdef327a6 ".xml"
; jstr jls_4f22591ef529511b ".vala"
; jstr jls_4fba3bc02b72ee9a "kotlin"
; jstr jls_5109d85d95fece78 "pm"
; jstr jls_51aaf9dbcf1c573b "nim"
; jstr jls_53ef0bc0462df46b "Erl"
; jstr jls_54768df6eeb13e17 "jl"
; jstr jls_54a8abc247260625 ".tcl"
; jstr jls_54d54a126a783bc9 "ex"
; jstr jls_5520a69fa21fd647 "Obx"
; jstr jls_56121cc37d7123e6 "fortran"
; jstr jls_57c2877c1d84c4b4 "pascal"
; jstr jls_58e53d1324eef626 "ruby"
; jstr jls_5f075ae3e1f9d038 "Go"
; jstr jls_5f202e7ab75f00af "groovy"
; jstr jls_5f4e13032956c0d5 "objective-c"
; jstr jls_6217c07ff169f6ab "ocaml"
; jstr jls_622c84b69ee448a0 "erlang"
; jstr jls_64e88b02ad08079e "haskell"
; jstr jls_65537cff340d612a ".erl"
; jstr jls_658bab5fa90fe39b ".go"
; jstr jls_659f980de7c59f59 ".m"
; jstr jls_6a2389c404bc1b33 "Ts"
; jstr jls_6c94f94775881c65 ".janet"
; jstr jls_6c9d84309d23da06 ".ts"
; jstr jls_6ce809eacf90ba12 "c++"
; jstr jls_6f6c8086c9cdafb6 "Ex"
; jstr jls_6f8f57715090da26 "m"
; jstr jls_718e6432f4f16bc1 ".c"
; jstr jls_7230819c8e078d64 ".adb"
; jstr jls_72812e30873455dc "rust"
; jstr jls_74b565865a192cc8 "elixir"
; jstr jls_75ee6454e5813bce "objectpascal"
; jstr jls_76d9fd4252c9a67c ".as"
; jstr jls_783730aa15888b20 ".lua"
; jstr jls_789406d01073ca17 "hs"
; jstr jls_7b3a7a628c6e84b2 "scm"
; jstr jls_7c5cc52fdb69c634 "asm"
; jstr jls_818056dbd7e20124 "swift"
; jstr jls_823f74ea0e79df7b ".nim"
; jstr jls_84fa3bbe0c2c0a62 "Vala"
; jstr jls_893e118ae24cb95f ".cpp"
; jstr jls_8974eac3373d78f8 ".elm"
; jstr jls_8b847cfae498e96e "Cs"
; jstr jls_8c8d357b5e872bba "ada"
; jstr jls_8e4364411aa4681a "Pl"
; jstr jls_8fa14cdd754f91cc "f"
; jstr jls_9118ba1d3d17e97c ".wren"
; jstr jls_9172355f8fdcb611 ".rkt"
; jstr jls_920c6e33c63b403e ".jl"
; jstr jls_93a398871e8ab5b0 ".f90"
; jstr jls_93f725a07423fe1c "java"
; jstr jls_95cc64dd2825f9df "cs"
; jstr jls_96e062a723e29cdb "Scm"
; jstr jls_974c9ac2ea02e1dc ".ada"
; jstr jls_9830e1f81f623b33 "ml"
; jstr jls_98eebfa0127afa6c "racket"
; jstr jls_9af3ebebe4a0f2a5 ".js"
; jstr jls_9d409b75625b18c4 "elm"
; jstr jls_9d8b53df82ebf3b7 "cplusplus"
; jstr jls_9e3f4f69757d07f6 "rb"
; jstr jls_9eaa46a5a71b34ff ".asm"
; jstr jls_a0ac1dcc87f7ea35 "cbl"
; jstr jls_a126938e81ed02e7 ".kts"
; jstr jls_a1332709116693dd ".lisp"
; jstr jls_a20d785dbacb8f41 "csharp"
; jstr jls_a356e8c600f81e4c ".rs"
; jstr jls_a636bcf354a837fb "erl"
; jstr jls_a9548f83764f3733 "Rb"
; jstr jls_ae832e9b5bda2699 "Swift"
; jstr jls_b3070ec680a05a27 ".xsl"
; jstr jls_b3b2a915350053dd "Janet"
; jstr jls_baad2c48e66fbc14 "scala"
; jstr jls_bb14127678960fae "dart"
; jstr jls_bc5c47b2bca00caa "exs"
; jstr jls_bd9115c236b8baae "janet"
; jstr jls_bebe09112fa39f76 "obx"
; jstr jls_c13638446be2ff22 ".java"
; jstr jls_c2e285cb33cecdbe "julia"
; jstr jls_c3b86d4a7b949762 ".zig"
; jstr jls_c6c23ec3b7cd6e1c "Hx"
; jstr jls_c773063257201c66 "grain"
; jstr jls_c8bf847fe0b4c08e ".groovy"
; jstr jls_c9d5289b642b53d7 ".pm"
; jstr jls_cc8f0c0e5a5cef9b ".json"
; jstr jls_cca5d6e27163a292 ".rb"
; jstr jls_cd0acfe085eeb0f8 "pas"
; jstr jls_cd73dcff5d77a5e5 ".hx"
; jstr jls_ce6fd7d7bd6d7526 ".swift"
; jstr jls_cf37c17a233d3e68 "Asm"
; jstr jls_d1048d6b20145217 "cobol"
; jstr jls_d384bbfa2b16cec1 "Jl"
; jstr jls_d4f5a33e45ed97b3 "Lisp"
; jstr jls_d692bc40d83423d2 "gr"
; jstr jls_d806fef277ad5fec "oberon"
; jstr jls_db4a39bf594c9fbc "Cpp"
; jstr jls_dd5b959833e219c3 "tcl"
; jstr jls_de118786b5cddc31 "c23"
; jstr jls_de9b9ed78d7e2e1d "javascript"
; jstr jls_debd6b4842117b40 "ObjC"
; jstr jls_df679be21aaee246 ".s"
; jstr jls_df7fda987a7c290c "Hs"
; jstr jls_dfed5bc177b87ab3 "py"
; jstr jls_e1dba91e0b57fc67 ".scm"
; jstr jls_e51aa668fe01ecef "Nim"
; jstr jls_e7a106f82901bc33 ".ex"
; jstr jls_ea29795835fe753a "wren"
; jstr jls_ec28e1a7b82831c8 "Kt"
; jstr jls_f0324f8c0232f44a "Js"
; jstr jls_f1e1f97d13114e86 "Zig"
; jstr jls_f36d3843919d2c0a "objc"
; jstr jls_f5a6bf51470e7af8 ".ml"
; jstr jls_f5e265d607cb7200 "Rust"
; jstr jls_f6e51f7f461aeb90 "Pas"
; jstr jls_f83a0aa1f9ca0f7d "perl"
; jstr jls_f8dbbbdb3b80b4f1 "lua"
; jstr jls_f970e2767d0cfe75 "as"
; jstr jls_fe994323ec74afa0 "Cbl"
; jstr jls_fea2914e56d7102f ".dart"

