package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 発生中警報情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2007/01/30 v2_2-28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2007/01/30 服部 俊平 v2_2-28 変更
 */
public final class GenDuringAlarmInfo implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenDuringAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報発生日時です。
     */
    private String khatuDt = null;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 計測端子種別CDです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 極性です。
     */
    private String kyokusei = null;

    /**
     * 計測単位CDです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別名称1です。
     */
    private String setteisbtNm1 = null;

    /**
     * 設定値識別名称2です。
     */
    private String setteisbtNm2 = null;

    /**
     * 設定値1です。
     */
    private BigDecimal setteiVal1 = null;

    /**
     * 設定値2です。
     */
    private BigDecimal setteiVal2 = null;

    /**
     * 検出値名称です。
     */
    private String detectValNm = null;

    /**
     * 共有フラグ名称です。
     */
    private String commonFlgNm = null;

    /**
     * 計測値エラー名称です。
     */
    private String keisokuErrNm = null;

    //v2_2-28 追加開始
    /**
     * 設定値状態識別CDです。
     */
    private int setteiJyotaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 設定値状態識別名称です。
     */
    private String setteiJyotaiSbtNm = null;
    //v2_2-28 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenDuringAlarmInfo() {

    }


    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {

        return sotiIfCd;
    }


    /**
     * <p>[概 要] 設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {

        sotiIfCd = newSotiIfCd;
    }


    /**
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public String getKhatuDt() {

        return khatuDt;
    }


    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKhatuDt 警報発生日時
     */
    public void setKhatuDt(String newKhatuDt) {

        khatuDt = newKhatuDt;
    }


    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {

        return keihouCd;
    }


    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {

        keihouCd = newKeihouCd;
    }


    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {

        return keihouNm;
    }


    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {

        keihouNm = newKeihouNm;
    }


    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {

        return keihousbtCd;
    }


    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {

        keihousbtCd = newKeihousbtCd;
    }


    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {

        return keihousbtNm;
    }


    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {

        keihousbtNm = newKeihousbtNm;
    }


    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {

        return keihodtSbt;
    }


    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {

        keihodtSbt = newKeihodtSbt;
    }


    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {

        return keihoSibtCd;
    }


    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {

        keihoSibtCd = newKeihoSibtCd;
    }


    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    public int getTaioubunruiCd() {

        return taioubunruiCd;
    }


    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {

        taioubunruiCd = newTaioubunruiCd;
    }


    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {

        return taioubunruiNm;
    }


    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {

        taioubunruiNm = newTaioubunruiNm;
    }


    /**
     * <p>[概 要] 計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別CD
     */
    public int getKeisokutansisbtCd() {

        return keisokutansisbtCd;
    }


    /**
     * <p>[概 要] 計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別CD
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {

        keisokutansisbtCd = newKeisokutansisbtCd;
    }


    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokusei() {

        return kyokusei;
    }


    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {

        kyokusei = newKyokusei;
    }


    /**
     * <p>[概 要] 計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位CD
     */
    public int getKeisokutaniCd() {

        return keisokutaniCd;
    }


    /**
     * <p>[概 要] 計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位CD
     */
    public void setKeisokutaniCd(int newKeisokutaniCd) {

        keisokutaniCd = newKeisokutaniCd;
    }


    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {

        return keisokutaniNm;
    }


    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {

        keisokutaniNm = newKeisokutaniNm;
    }


    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int getKeisokuErrCd() {

        return keisokuErrCd;
    }


    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {

        keisokuErrCd = newKeisokuErrCd;
    }


    /**
     * <p>[概 要] 設定値識別名称1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称1
     */
    public String getSetteisbtNm1() {

        return setteisbtNm1;
    }


    /**
     * <p>[概 要] 設定値識別名称1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm1 設定値識別名称1
     */
    public void setSetteisbtNm1(String newSetteisbtNm1) {

        setteisbtNm1 = newSetteisbtNm1;
    }


    /**
     * <p>[概 要] 設定値識別名称2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別名称2
     */
    public String getSetteisbtNm2() {

        return setteisbtNm2;
    }


    /**
     * <p>[概 要] 設定値識別名称2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtNm2 設定値識別名称2
     */
    public void setSetteisbtNm2(String newSetteisbtNm2) {

        setteisbtNm2 = newSetteisbtNm2;
    }


    /**
     * <p>[概 要] 設定値1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値1
     */
    public BigDecimal getSetteiVal1() {

        return setteiVal1;
    }


    /**
     * <p>[概 要] 設定値1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiVal1 設定値1
     */
    public void setSetteiVal1(BigDecimal newSetteiVal1) {

        setteiVal1 = newSetteiVal1;
    }


    /**
     * <p>[概 要] 設定値2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値2
     */
    public BigDecimal getSetteiVal2() {

        return setteiVal2;
    }


    /**
     * <p>[概 要] 設定値2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiVal2 設定値2
     */
    public void setSetteiVal2(BigDecimal newSetteiVal2) {

        setteiVal2 = newSetteiVal2;
    }


    /**
     * <p>[概 要] 検出値名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検出値名称
     */
    public String getDetectValNm() {

        return detectValNm;
    }


    /**
     * <p>[概 要] 検出値名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetectValNm 検出値名称
     */
    public void setDetectValNm(String newDetectValNm) {

        detectValNm = newDetectValNm;
    }


    /**
     * <p>[概 要] 共有フラグ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ名称
     */
    public String getCommonFlgNm() {

        return commonFlgNm;
    }


    /**
     * <p>[概 要] 共有フラグ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonFlgNm 共有フラグ名称
     */
    public void setCommonFlgNm(String newCommonFlgNm) {

        commonFlgNm = newCommonFlgNm;
    }


    /**
     * <p>[概 要] 計測値エラー名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラー名称
     */
    public String getKeisokuErrNm() {

        return keisokuErrNm;
    }


    /**
     * <p>[概 要] 計測値エラー名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrNm 計測値エラー名称
     */
    public void setKeisokuErrNm(String newKeisokuErrNm) {

        keisokuErrNm = newKeisokuErrNm;
    }


    /**
     * <p>[概 要] 設定値状態識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-28 追加</p>
     * @return setteiJyotaiSbtCd 設定値状態識別CD
     */
    public int getSetteiJyotaiSbtCd() {

        return setteiJyotaiSbtCd;
    }

    
    /**
     * <p>[概 要] 設定値状態識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-28 追加</p>
     * @param newSetteiJyotaiSbtCd 設定値状態識別CD
     */
    public void setSetteiJyotaiSbtCd(int newSetteiJyotaiSbtCd) {

        setteiJyotaiSbtCd = newSetteiJyotaiSbtCd;
    }

    
    /**
     * <p>[概 要] 設定値状態識別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-28 追加</p>
     * @return setteiJyotaiSbtNm 設定値状態識別名称
     */
    public String getSetteiJyotaiSbtNm() {

        return setteiJyotaiSbtNm;
    }

    /**
     * <p>[概 要] 設定値状態識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/30 v2_2-28 追加</p>
     * @param newSetteiJyotaiSbtNm 設定値状態識別名称
     */
    public void setSetteiJyotaiSbtNm(String newSetteiJyotaiSbtNm) {

        setteiJyotaiSbtNm = newSetteiJyotaiSbtNm;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index インデックス
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();
        sb.append("sotiIfCd[" + index + "] = ");
        sb.append(sotiIfCd);
        sb.append(", khatuDt[" + index + "] = ");
        sb.append(khatuDt);
        sb.append(", keihouCd[" + index + "] = ");
        sb.append(keihouCd);
        sb.append(", keihouNm[" + index + "] = ");
        sb.append(keihouNm);
        sb.append(", keihousbtCd[" + index + "] = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm[" + index + "] = ");
        sb.append(keihousbtNm);
        sb.append(", keihodtSbt[" + index + "] = ");
        sb.append(keihodtSbt);
        sb.append(", keihoSibtCd[" + index + "] = ");
        sb.append(keihoSibtCd);
        sb.append(", taioubunruiCd[" + index + "] = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm[" + index + "] = ");
        sb.append(taioubunruiNm);
        sb.append(", keisokutansisbtCd[" + index + "] = ");
        sb.append(keisokutansisbtCd);
        sb.append(", kyokusei[" + index + "] = ");
        sb.append(kyokusei);
        sb.append(", keisokutaniCd[" + index + "] = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokutaniNm[" + index + "] = ");
        sb.append(keisokutaniNm);
        sb.append(", keisokuErrCd[" + index + "] = ");
        sb.append(keisokuErrCd);
        sb.append(", setteisbtNm1[" + index + "] = ");
        sb.append(setteisbtNm1);
        sb.append(", setteisbtNm2[" + index + "] = ");
        sb.append(setteisbtNm2);
        sb.append(", setteiVal1[" + index + "] = ");
        sb.append(setteiVal1);
        sb.append(", setteiVal2[" + index + "] = ");
        sb.append(setteiVal2);
        sb.append(", detectValNm[" + index + "] = ");
        sb.append(detectValNm);
        sb.append(", commonFlgNm[" + index + "] = ");
        sb.append(commonFlgNm);
        sb.append(", keisokuErrNm[" + index + "] = ");
        sb.append(keisokuErrNm);
        //v2_2-28 追加開始
        sb.append(", setteiJyotaiSbtCd[" + index + "] = ");
        sb.append(setteiJyotaiSbtCd);
        sb.append(", setteiJyotaiSbtNm[" + index + "] = ");
        sb.append(setteiJyotaiSbtNm);
        //v2_2-28 追加終了
        
        return sb.toString();
    }

}

/*
 * $Log: GenDuringAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

