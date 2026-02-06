package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] システム警報試験結果取得応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class SystemAlarmTestRsltGetReplyMsgBO extends AbstractSystemAlarmTestResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestRsltGetReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サービスセンタ情報です。
     */
    private ServcntInfoBO servcntInfoBO = null;

    /**
     * 情報転送装置情報です。
     */
    private InfoTransEquipInfoBO infoTransEquipInfoBO = null;

    /**
     * 試験結果Ｍ系ＣＤです。
     */
    private int sikenkmCd = NullValueConstants.INT_NULL;

    /**
     * 試験結果Ｂ系ＣＤです。
     */
    private int sikenkbCd = NullValueConstants.INT_NULL;

    /**
     * 試験状態ＣＤです。
     */
    private String sknjisCd = null;

    /**
     * 試験実施日時です。
     */
    private Timestamp sikenMdt = null;

    /**
     * 状態種別フラグです。
     */
    private int jyotaisbtFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    SystemAlarmTestRsltGetReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);

    }


    /**
     * <p>[概 要] サービスセンタ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報
     */
    public ServcntInfoBO getServcntInfoBO() {

        return servcntInfoBO;
    }


    /**
     * <p>[概 要] サービスセンタ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServcntInfoBO サービスセンタ情報
     */
    public void setServcntInfoBO(ServcntInfoBO newServcntInfoBO) {

        servcntInfoBO = newServcntInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public InfoTransEquipInfoBO getInfoTransEquipInfoBO() {

        return infoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(InfoTransEquipInfoBO newInfoTransEquipInfoBO) {

        infoTransEquipInfoBO = newInfoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｍ系ＣＤ
     */
    public int getSikenkmCd() {
        return sikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkmCd 試験結果Ｍ系ＣＤ
     */
    public void setSikenkmCd(int newSikenkmCd) {
        sikenkmCd = newSikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｂ系ＣＤ
     */
    public int getSikenkbCd() {
        return sikenkbCd;
    }

    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkbCd 試験結果Ｂ系ＣＤ
     */
    public void setSikenkbCd(int newSikenkbCd) {
        sikenkbCd = newSikenkbCd;
    }

    /**
     * <p>[概 要] 試験状態ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態ＣＤ
     */
    public String getSknjisCd() {
        return sknjisCd;
    }

    /**
     * <p>[概 要] 試験状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisCd 試験状態ＣＤ
     */
    public void setSknjisCd(String newSknjisCd) {
        sknjisCd = newSknjisCd;
    }

    /**
     * <p>[概 要] 試験実施日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験実施日時
     */
    public Timestamp getSikenMdt() {
        return sikenMdt;
    }

    /**
     * <p>[概 要] 試験実施日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenMdt 試験実施日時
     */
    public void setSikenMdt(Timestamp newSikenMdt) {
        sikenMdt = newSikenMdt;
    }

    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaisbtFlg() {
        return jyotaisbtFlg;
    }

    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaisbtFlg 状態種別フラグ
     */
    public void setJyotaisbtFlg(int newJyotaisbtFlg) {
        jyotaisbtFlg = newJyotaisbtFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", servcntInfoBO = ");
        sb.append(servcntInfoBO);
        sb.append(", infoTransEquipInfoBO = ");
        sb.append(infoTransEquipInfoBO);
        sb.append(", sikenkmCd = ");
        sb.append(sikenkmCd);
        sb.append(", sikenkbCd = ");
        sb.append(sikenkbCd);
        sb.append(", sknjisCd = ");
        sb.append(sknjisCd);
        sb.append(", sikenMdt = ");
        sb.append(sikenMdt);
        sb.append(", jyotaisbtFlg = ");
        sb.append(jyotaisbtFlg);

        return sb.toString();

    }
}

/*
 * $Log: SystemAlarmTestRsltGetReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */