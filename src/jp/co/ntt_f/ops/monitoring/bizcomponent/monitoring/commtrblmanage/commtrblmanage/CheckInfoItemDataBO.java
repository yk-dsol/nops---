package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報項目情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class CheckInfoItemDataBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoItemDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private SotiId sotiId = SotiId.NULL;

    /**
     * 警報種別CDです。
     */
    private KeihouSbtCd keihouSbtCd = KeihouSbtCd.NULL;

    /**
     * 時計情報です。
     */
    private Timestamp clockInfo;
    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public SotiId getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(SotiId newSotiId) {

        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public KeihouSbtCd getKeihouSbtCd() {

        return keihouSbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCd 警報種別CD
     */
    public void setKeihouSbtCd(KeihouSbtCd newKeihouSbtCd) {

        keihouSbtCd = newKeihouSbtCd;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getClockInfo() {

        return clockInfo;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClockInfo 時計情報
     */
    public void setClockInfo(Timestamp newClockInfo) {

        clockInfo = newClockInfo;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {

        return new DiAlarmNoticeGroup();
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("{");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", keihouSbtCd = ");
        sb.append(keihouSbtCd);
        sb.append(", clockInfo = ");
        sb.append(clockInfo);
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: CheckInfoItemDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */